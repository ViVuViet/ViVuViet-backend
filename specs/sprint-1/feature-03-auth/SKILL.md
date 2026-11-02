---
name: feature-03-auth
description: Tra cứu và cập nhật đặc tả xác thực và phân quyền Sprint 1 của Vi Vu Việt, gồm UC, user story, tiêu chí chấp nhận, quy tắc và ca kiểm thử.
---

# Feature 3 — Xác thực và phân quyền

**Mã chức năng:** F03 · **Sprint:** 1 / WBS 1.3 · **Use case:** UC01 · **Tác nhân:** người dùng, quản trị hãng, tài xế. Dùng đặc tả này khi phân tích hoặc kiểm thử đăng ký, đăng nhập, phiên đăng nhập và phân quyền. Các ID UC và US được giữ theo `user-stories.md` của repo nhóm. ID AC, BR và TC được đề xuất cho tài liệu này; các ca TC bên dưới chưa xác nhận đã chạy.

**Nguồn kiểm tra:** `Controller/Auth/AuthController.java`, `Service/Auth/Implement/AuthServiceImpl.java`, `Security/SecurityConfig.java`, `Security/CompanyAuthorization.java` trong `src/main/java/com/example/Vi_vu_Viet`. Trạng thái và HTTP code cần đối chiếu lại khi backend thay đổi. Quy ước request body thường bọc trong `wsRequest`, response trong `wsResponse`.

## UC01 — Xác thực và kiểm soát truy cập

**Mục tiêu:** người dùng tạo tài khoản, đăng nhập, duy trì hoặc kết thúc phiên và được kiểm tra quyền. Điều kiện trước cho thao tác bảo vệ là access token hợp lệ; thao tác theo hãng yêu cầu membership đang hoạt động và vai trò phù hợp. Thành công trả dữ liệu theo endpoint; lỗi trả response phù hợp và không cấp quyền.

### US-01.1 — API đăng ký, đăng nhập và phân quyền

Là người dùng, tôi muốn đăng ký, đăng nhập và được xác minh quyền để sử dụng đúng chức năng của mình.

| AC | Tiêu chí chấp nhận | BR | TC |
| --- | --- | --- | --- |
| AC-01.1.1 | Đăng ký với thông tin hợp lệ trả thông tin tài khoản, mật khẩu được lưu dưới dạng hash. | BR-01.1, BR-01.2 | TC-01.1.1, TC-01.1.2 |
| AC-01.1.2 | Đăng nhập tài khoản đang hoạt động với mật khẩu đúng trả access token và refresh token; sai thông tin hoặc tài khoản không hoạt động bị từ chối. | BR-01.3 | TC-01.1.3, TC-01.1.4 |
| AC-01.1.3 | Refresh token hợp lệ tạo phiên mới và thu hồi phiên cũ; token cũ, hết hạn hoặc đã thu hồi bị từ chối. | BR-01.4 | TC-01.1.5, TC-01.1.6 |
| AC-01.1.4 | Đăng xuất thu hồi phiên và đưa access token vào blacklist; request bảo vệ sau đó bị từ chối. | BR-01.5 | TC-01.1.7 |
| AC-01.1.5 | API quản trị hãng chỉ cho phép người có vai trò `COMPANY_ADMIN` đang hoạt động tại đúng hãng; request không có token bị từ chối. | BR-01.6 | TC-01.1.8, TC-01.1.9 |

### US-01.2 — Giao diện đăng nhập và bảo vệ màn hình

Là khách hàng, quản trị viên hoặc tài xế, tôi muốn đăng nhập qua giao diện và chỉ truy cập các chức năng theo quyền của mình.

| AC | Tiêu chí chấp nhận | BR | TC |
| --- | --- | --- | --- |
| AC-01.2.1 | Form gửi thông tin đăng nhập và hiển thị lỗi khi backend từ chối; đăng nhập thành công chuyển tới khu vực phù hợp. | BR-01.3 | TC-01.2.1 |
| AC-01.2.2 | Mở màn quản trị khi không có phiên hoặc không có quyền hãng bị chặn; tài khoản đủ quyền truy cập được. | BR-01.6 | TC-01.2.2 |

Giao diện tài xế chưa được đối chiếu trong workspace; AC giao diện là tiêu chí cần nghiệm thu.

## Quy tắc nghiệp vụ

- **BR-01.1:** Phải có ít nhất email hoặc số điện thoại; giá trị đã đăng ký không được trùng sau chuẩn hóa.
- **BR-01.2:** Mật khẩu không được lưu dưới dạng văn bản gốc. Đăng ký mặc định tạo tài khoản `ACTIVE`.
- **BR-01.3:** Đăng nhập dùng email hoặc số điện thoại, tài khoản phải `ACTIVE` và mật khẩu khớp.
- **BR-01.4:** Refresh token phải thuộc phiên chưa bị thu hồi, chưa hết hạn và tài khoản còn hoạt động; refresh thu hồi phiên cũ.
- **BR-01.5:** Đăng xuất đưa access token vào blacklist và thu hồi phiên tương ứng.
- **BR-01.6:** Phân quyền quản trị theo `company_id` và vai trò; người dùng hãng khác không được quản trị hãng được yêu cầu.

## Ca kiểm thử và truy vết ngược

Các TC sau là **đề xuất**, kết quả là kỳ vọng, không phải bằng chứng đã chạy. Chuẩn bị tài khoản hoạt động, tài khoản bị khóa, hai hãng A/B và admin chỉ thuộc A.

| TC | Bước / dữ liệu | Kết quả kỳ vọng | Truy vết TC → AC → US → BR |
| --- | --- | --- | --- |
| TC-01.1.1 | `POST /api/v1/auth/register` với tên, email mới và mật khẩu hợp lệ. | Nhận tài khoản; không lộ mật khẩu, DB lưu hash. | AC-01.1.1 → US-01.1 → BR-01.1, BR-01.2 |
| TC-01.1.2 | Đăng ký email đã có, rồi thử bỏ cả email và số điện thoại. | Lần lượt bị từ chối trùng và thiếu thông tin. | AC-01.1.1 → US-01.1 → BR-01.1 |
| TC-01.1.3 | `POST /api/v1/auth/login` với email và mật khẩu đúng của tài khoản hoạt động. | Trả access token, refresh token. | AC-01.1.2 → US-01.1 → BR-01.3 |
| TC-01.1.4 | Đăng nhập sai mật khẩu và đăng nhập tài khoản bị khóa. | Cả hai bị từ chối, không nhận token. | AC-01.1.2 → US-01.1 → BR-01.3 |
| TC-01.1.5 | Dùng refresh token hợp lệ tại `POST /api/v1/auth/refresh`, sau đó dùng lại token cũ. | Lần đầu cấp token mới; lần hai bị từ chối. | AC-01.1.3 → US-01.1 → BR-01.4 |
| TC-01.1.6 | Refresh với token hết hạn hoặc phiên đã thu hồi. | Bị từ chối, không cấp phiên mới. | AC-01.1.3 → US-01.1 → BR-01.4 |
| TC-01.1.7 | Đăng nhập, `POST /api/v1/auth/logout` bằng Bearer, rồi `GET /api/v1/me` với token cũ. | Đăng xuất thành công; token cũ không truy cập được. | AC-01.1.4 → US-01.1 → BR-01.5 |
| TC-01.1.8 | Admin hãng A gọi API tuyến của hãng B. | Bị từ chối quyền, không trả dữ liệu hãng B. | AC-01.1.5 → US-01.1 → BR-01.6 |
| TC-01.1.9 | Gọi API quản trị mà không gửi Bearer token. | Trả lỗi xác thực, không trả dữ liệu. | AC-01.1.5 → US-01.1 → BR-01.6 |
| TC-01.2.1 | Trên form nhập sai rồi đúng mật khẩu, quan sát lỗi và chuyển màn. | Lần sai có thông báo; lần đúng chuyển màn phù hợp. | AC-01.2.1 → US-01.2 → BR-01.3 |
| TC-01.2.2 | Mở màn quản trị với khách chưa đăng nhập, tài khoản sai quyền và admin đúng hãng. | Hai trường hợp đầu bị chặn; admin đúng hãng vào được. | AC-01.2.2 → US-01.2 → BR-01.6 |
