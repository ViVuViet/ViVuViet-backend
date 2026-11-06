---
name: feature-04-routes-trips
description: Tra cứu và cập nhật đặc tả quản lý tuyến và chuyến xe Sprint 1 của Vi Vu Việt, bao gồm tạo, sửa, xóa, UC, US, AC, quy tắc và kiểm thử.
---

# Feature 4 — Quản lý tuyến đường và chuyến xe

**Mã chức năng:** F04 · **Sprint:** 1 / WBS 1.4 · **Use case:** UC02 · **Tác nhân:** quản trị hãng, khách hàng. Dùng đặc tả khi phân tích hoặc kiểm thử tuyến và chuyến, đặc biệt tạo, sửa, xóa chuyến. UC02 và US-02.1/.2 giữ theo `user-stories.md` repo nhóm; AC, BR, TC là ID đề xuất. Ca TC ở đây chưa xác nhận đã chạy.

**Nguồn kiểm tra:** `Controller/Trip/RouteController.java`, `TripManagementController.java`, `PublicTripController.java`, `Service/Trip/Implement/RouteServiceImpl.java`, `TripServiceImpl.java`, `TripSearchServiceImpl.java`. Đường dẫn tính từ `src/main/java/com/example/Vi_vu_Viet`. Request tạo/sửa dùng cấu trúc `wsRequest`. Mã HTTP phản ánh code hiện tại.

## UC02 — Quản lý và tra cứu chuyến

**Mục tiêu:** quản trị viên quản lý tuyến, tạo/sửa/xóa hoặc công bố chuyến và khách tìm chuyến được mở bán. Điều kiện trước cho API quản trị là tài khoản có vai trò quản trị hãng tương ứng. Chuyến và tuyến được xác định trong phạm vi hãng.

### US-02.1 — Quản lý tuyến và chuyến qua API

Là quản trị viên hãng, tôi muốn quản lý tuyến và vòng đời chuyến để điều hành lịch trình và mở bán.

| AC | Tiêu chí chấp nhận | BR | TC |
| --- | --- | --- | --- |
| AC-02.1.1 | Tạo tuyến với hai khu vực hoạt động, khác nhau và mã tuyến duy nhất trong hãng; xem và sửa tuyến của hãng. | BR-02.1, BR-02.2 | TC-02.1.1, TC-02.1.2 |
| AC-02.1.2 | Tạo chuyến từ tuyến hoạt động của hãng với mã và lịch hợp lệ. Kết quả là `DRAFT`, bán vé `CLOSED`. | BR-02.3, BR-02.4 | TC-02.1.3, TC-02.1.4 |
| AC-02.1.3 | Sửa chuyến nháp đóng bán, có ít nhất một trường thay đổi và lịch sau sửa hợp lệ. | BR-02.3, BR-02.5 | TC-02.1.5, TC-02.1.6 |
| AC-02.1.4 | Công bố chuyến nháp hợp lệ có giá tuyến dương và xe hoạt động đã phân công với sơ đồ ghế. | BR-02.6 | TC-02.1.7, TC-02.1.8 |
| AC-02.1.5 | Xóa chuyến nháp đang đóng bán và không có lịch sử đơn, vé hoặc sự cố; từ chối các trường hợp còn lại. | BR-02.7 | TC-02.1.9, TC-02.1.10 |
| AC-02.1.6 | Hủy chuyến chưa khởi hành, đóng bán và cập nhật các đơn/vé liên quan; không hủy chuyến đã bắt đầu. | BR-02.8 | TC-02.1.11, TC-02.1.12 |

### US-02.2 — Giao diện quản lý tuyến, chuyến và tìm kiếm

Là quản trị viên hoặc khách hàng, tôi muốn quản lý lịch chuyến hoặc tra cứu chuyến phù hợp để vận hành và lựa chọn hành trình.

| AC | Tiêu chí chấp nhận | BR | TC |
| --- | --- | --- | --- |
| AC-02.2.1 | Quản trị viên xem danh sách và chi tiết chuyến, thực hiện tạo, sửa, xóa theo điều kiện trạng thái; màn hình hiển thị lỗi khi API từ chối. | BR-02.3, BR-02.5, BR-02.7 | TC-02.2.1 |
| AC-02.2.2 | Khách chọn điểm đi, điểm đến và ngày; kết quả lấy từ API tìm chuyến và mở được chi tiết chuyến được trả về. | BR-02.9 | TC-02.2.2 |

Giao diện là tiêu chí cần nghiệm thu riêng. Tài liệu cũ nêu xóa tuyến, nhưng `RouteController` hiện cung cấp GET, POST và PATCH, chưa có DELETE tuyến; cần xác nhận yêu cầu xóa tuyến trước khi coi chức năng đó là đã hỗ trợ.

## Quy tắc nghiệp vụ

- **BR-02.1:** Khu vực đầu và cuối phải hoạt động, khác nhau; mã tuyến được chuẩn hóa và duy nhất theo hãng.
- **BR-02.2:** Quản trị tuyến/chuyến yêu cầu vai trò quản trị hợp lệ ở hãng trong URL.
- **BR-02.3:** Giờ đến dự kiến sau giờ khởi hành và hạn đặt trước giờ khởi hành; nếu không nhập hạn đặt khi tạo, mặc định trước khởi hành 30 phút.
- **BR-02.4:** Tuyến phải hoạt động và thuộc hãng; mã chuyến duy nhất theo hãng. Chuyến mới ở `DRAFT` và `CLOSED`.
- **BR-02.5:** Chỉ cập nhật chuyến `DRAFT` và `CLOSED`. Nếu chỉ đổi giờ khởi hành, giờ đến và hạn đặt tự dịch cùng khoảng thời gian.
- **BR-02.6:** Công bố cần chuyến nháp đóng bán, hạn đặt chưa qua, giá mặc định tuyến dương, xe hoạt động và sơ đồ ghế hợp lệ; kết quả `SCHEDULED` và `OPEN`.
- **BR-02.7:** Xóa chỉ áp dụng chuyến `DRAFT`, `CLOSED`, chưa khởi hành, không có lịch sử đơn/vé/sự cố.
- **BR-02.8:** Chỉ hủy chuyến `DRAFT` hoặc `SCHEDULED` chưa khởi hành. Đơn/vé còn hiệu lực được hủy; giữ chỗ hết hạn thành `EXPIRED`.
- **BR-02.9:** Tìm kiếm công khai áp dụng điều kiện điểm đi, điểm đến, ngày và điều kiện mở bán theo logic `TripSearchServiceImpl`.

## Ca kiểm thử và truy vết ngược

Các TC là **đề xuất**, chưa khẳng định đã chạy. Chuẩn bị hãng A, admin A, tuyến hoạt động A, xe hoạt động có sơ đồ ghế và tài khoản khách. Dùng `/api/v1/bus-companies/{company_id}/routes` và `.../trips` cho API quản trị.

| TC | Bước / dữ liệu | Kết quả kỳ vọng | Truy vết TC → AC → US → BR |
| --- | --- | --- | --- |
| TC-02.1.1 | `POST /routes` với mã mới và hai khu vực hoạt động khác nhau; `GET` chi tiết. | Tạo thành công, đọc lại đúng dữ liệu hãng. | AC-02.1.1 → US-02.1 → BR-02.1, BR-02.2 |
| TC-02.1.2 | Tạo tuyến trùng mã hoặc có cùng điểm đi/đến. | Request bị từ chối; không tạo thêm tuyến. | AC-02.1.1 → US-02.1 → BR-02.1 |
| TC-02.1.3 | `POST /trips` với tuyến hoạt động, mã mới, giờ đến sau giờ đi. | Chuyến được tạo `DRAFT/CLOSED`; hạn đặt mặc định trước giờ đi 30 phút. | AC-02.1.2 → US-02.1 → BR-02.3, BR-02.4 |
| TC-02.1.4 | Tạo chuyến trùng mã, tuyến không hoạt động, hoặc giờ đến không sau giờ đi. | Mỗi request bị từ chối; không tạo chuyến mới. | AC-02.1.2 → US-02.1 → BR-02.3, BR-02.4 |
| TC-02.1.5 | `PATCH /trips/{id}` chuyến nháp, chỉ tăng giờ khởi hành một giờ. | Giờ đi, giờ đến và hạn đặt tăng một giờ. | AC-02.1.3 → US-02.1 → BR-02.3, BR-02.5 |
| TC-02.1.6 | PATCH chuyến đã công bố hoặc gửi body không có trường thay đổi. | Bị từ chối; dữ liệu chuyến không đổi. | AC-02.1.3 → US-02.1 → BR-02.5 |
| TC-02.1.7 | Phân công xe hợp lệ, `POST /trips/{id}/publish` cho chuyến nháp hợp lệ. | Trả chuyến `SCHEDULED/OPEN` với ghế được ghi nhận. | AC-02.1.4 → US-02.1 → BR-02.6 |
| TC-02.1.8 | Công bố khi chưa phân công xe hoặc giá tuyến bằng 0. | Bị từ chối; chuyến không mở bán. | AC-02.1.4 → US-02.1 → BR-02.6 |
| TC-02.1.9 | `DELETE /trips/{id}` cho chuyến nháp đóng bán, không có đơn/vé/sự cố. | Xóa thành công; GET chi tiết không tìm thấy chuyến. | AC-02.1.5 → US-02.1 → BR-02.7 |
| TC-02.1.10 | DELETE chuyến đã công bố hoặc chuyến nháp có lịch sử vé. | HTTP 409, dữ liệu vẫn tồn tại. | AC-02.1.5 → US-02.1 → BR-02.7 |
| TC-02.1.11 | Hủy chuyến chưa chạy có đơn xác nhận và giữ chỗ. | Chuyến `CANCELLED/CLOSED`; đơn và vé hiệu lực `CANCELLED`; giữ chỗ hết hạn `EXPIRED`. | AC-02.1.6 → US-02.1 → BR-02.8 |
| TC-02.1.12 | Hủy chuyến đã có giờ khởi hành thực tế. | HTTP 409; trạng thái không đổi. | AC-02.1.6 → US-02.1 → BR-02.8 |
| TC-02.2.1 | Admin tạo một chuyến, sửa khi nháp, xóa khi đủ điều kiện; thử sửa chuyến đã công bố. | Giao diện phản ánh thao tác thành công và hiển thị lỗi khi sửa bị từ chối. | AC-02.2.1 → US-02.2 → BR-02.3, BR-02.5, BR-02.7 |
| TC-02.2.2 | Khách tìm chuyến theo hai khu vực và ngày, mở chuyến trong kết quả. | Danh sách và chi tiết khớp response API tìm kiếm. | AC-02.2.2 → US-02.2 → BR-02.9 |

Trong `src/test/java/com/example/Vi_vu_Viet/RouteApiTests.java` có kiểm thử tạo, sửa, đếm và phân quyền tuyến; không mặc định ánh xạ những kiểm thử đó thành bằng chứng chạy các TC được đề xuất ở trên.
