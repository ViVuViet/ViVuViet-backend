---
name: feature-08-integration
description: Tra cứu và cập nhật đặc tả tích hợp và demo Sprint 2 của Vi Vu Việt, gồm phụ thuộc, tiêu chí nghiệm thu và ca kiểm thử liên quan.
---

# Feature 8 — Tích hợp và demo Sprint 2

**ID:** F08 · **WBS:** 2.3 · **Sprint:** 2 · **Kế hoạch:** 21–23/11/2026 · **Phụ trách:** Lại Quốc Minh, Đỗ Lê Hoàng.

Phạm vi là tích hợp các luồng đặt vé và điều hành để trình diễn, cùng dữ liệu và môi trường cần thiết. Đây là đặc tả nghiệm thu đề xuất; bảng sprint ghi 2.3 là `Not Started`. Không suy ra đã demo thành công từ sự tồn tại của mã hoặc dữ liệu mẫu.

Các mã F08, UC08, US-08, AC-08, BR-08 và TC-08 được đề xuất cho việc truy vết; cần nhóm xác nhận khi thống nhất danh mục ID chung.

Khi thực hiện, đối chiếu các đặc tả [F03](../../sprint-1/feature-03-auth/SKILL.md), [F04](../../sprint-1/feature-04-routes-trips/SKILL.md), [F06](../feature-06-booking/SKILL.md) và [F07](../feature-07-dispatch/SKILL.md). Chỉ xem `TC` bên dưới là các ca đề xuất cho đến khi có kết quả thực thi; liên kết kết quả và môi trường vào báo cáo kiểm thử thực tế khi có.

## UC và user story

### UC08.1 — Tích hợp luồng đặt vé và điều hành

**Tác nhân:** người tích hợp, quản trị hãng, khách hàng và tài xế. **Tiền điều kiện:** các dịch vụ sẵn sàng, dữ liệu và tài khoản phù hợp đã được chuẩn bị. **Kết quả:** mỗi vai trò quan sát được dữ liệu của mình xuyên suốt kịch bản.

**US-08.1 —** Là người tích hợp, tôi muốn kết nối các bước quản lý chuyến, phân công, đặt vé và xem lịch tài xế để có thể chạy một kịch bản xuyên suốt.

| AC | Tiêu chí nghiệm thu | Quy tắc | Test case |
| --- | --- | --- | --- |
| AC-08.1.1 | Chuyến có tuyến hợp lệ, xe và tài xế đủ điều kiện, sau khi được công bố có thể được tìm và đặt ghế. | BR-08.1, BR-08.2 | TC-08.1.1 |
| AC-08.1.2 | Tài xế được phân công xem được chuyến và số hành khách của các vé đã xác nhận. | BR-08.1, BR-08.3 | TC-08.1.2 |
| AC-08.1.3 | Người dùng không có quyền hãng hoặc không được phân công bị từ chối truy cập dữ liệu thuộc phạm vi đó. | BR-08.3 | TC-08.1.3 |

### UC08.2 — Chuẩn bị và trình diễn demo

**Tác nhân:** người phụ trách demo. **Tiền điều kiện:** môi trường được nhóm chọn và thông tin kết nối hợp lệ. **Kết quả:** kịch bản và kết quả có thể được nhóm kiểm tra lại.

**US-08.2 —** Là người phụ trách demo, tôi muốn chuẩn bị dữ liệu và kịch bản cho cả ba vai trò để trình bày kết quả Sprint 2.

| AC | Tiêu chí nghiệm thu | Quy tắc | Test case |
| --- | --- | --- | --- |
| AC-08.2.1 | Dữ liệu demo đủ hãng, tài khoản các vai trò, tuyến, chuyến, xe, tài xế và ghế để chạy kịch bản. | BR-08.2 | TC-08.2.1 |
| AC-08.2.2 | Người chạy ghi nhận thời điểm, môi trường, kết quả từng bước và các lỗi của kịch bản. | BR-08.4 | TC-08.2.2 |

## Quy tắc nghiệp vụ và điều kiện nghiệm thu

- **BR-08.1:** Các thao tác chuyến, phân công và đặt vé tuân thủ quyền và trạng thái trong F03, F04, F06 và F07; liên kết giữa các đặc tả không thay thế quy tắc chi tiết tại đó.
- **BR-08.2:** Dữ liệu demo phải đồng nhất về hãng, tuyến, chuyến, xe, tài xế và ghế. `scripts/seed-demo.sql` và `DemoDataSeeder` là nguồn tham khảo; cần kiểm tra phương án seed được chọn trước khi chạy.
- **BR-08.3:** Chỉ khách sở hữu đơn được xem đơn của mình; tài xế truy cập chuyến theo phân công và quyền thành viên của hãng.
- **BR-08.4:** Kết quả trình diễn là bằng chứng theo từng lần chạy. Sự tồn tại của seed hoặc commit không chứng minh đã nghiệm thu.

## Test case và truy vết ngược

| TC | Truy vết TC → AC → US → BR | Tiền điều kiện và bước thực hiện | Kết quả mong đợi | Tình trạng |
| --- | --- | --- | --- | --- |
| TC-08.1.1 | AC-08.1.1 → US-08.1 → BR-08.1, BR-08.2 | Đăng nhập admin; tạo chuyến hợp lệ, phân công xe/tài xế và công bố; dùng khách tìm chuyến và chọn ghế trống. | Chuyến công khai xuất hiện; khách tạo được đơn giữ chỗ theo F06. | Đề xuất, chưa ghi nhận thực thi |
| TC-08.1.2 | AC-08.1.2 → US-08.1 → BR-08.1, BR-08.3 | Xác nhận đơn từ TC-08.1.1; đăng nhập tài xế đã phân công và mở chi tiết chuyến. | Chuyến xuất hiện đúng tài xế; số khách và danh sách phản ánh vé xác nhận. | Đề xuất, chưa ghi nhận thực thi |
| TC-08.1.3 | AC-08.1.3 → US-08.1 → BR-08.3 | Đăng nhập tài xế khác hoặc tài khoản không có quyền; gọi chi tiết chuyến/đơn thuộc người khác. | Hệ thống từ chối, không trả dữ liệu được bảo vệ. | Đề xuất, chưa ghi nhận thực thi |
| TC-08.2.1 | AC-08.2.1 → US-08.2 → BR-08.2 | Kiểm tra dữ liệu trên môi trường demo cho từng thực thể và mối liên kết. | Có đủ dữ liệu tương thích để chạy TC-08.1.1 và TC-08.1.2. | Đề xuất, chưa ghi nhận thực thi |
| TC-08.2.2 | AC-08.2.2 → US-08.2 → BR-08.4 | Chạy kịch bản, ghi ngày giờ, môi trường, kết quả từng bước và lỗi nếu có. | Báo cáo cho phép truy lại các TC đã chạy và kết quả thực tế. | Đề xuất, chưa ghi nhận thực thi |

**Dấu vết mã:** `Configuration/DemoDataSeeder.java`, `scripts/seed-demo.sql`, `compose.yaml` trong backend. Không chứa bằng chứng độc lập về buổi demo 21–23/11.
