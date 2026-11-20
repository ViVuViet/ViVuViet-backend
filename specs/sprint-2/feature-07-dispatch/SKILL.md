---
name: feature-07-dispatch
description: Đặc tả Feature 7 quản lý xe, tài xế, phân công và điều hành chuyến của Vi Vu Việt, dùng khi phát triển hoặc kiểm thử nghiệp vụ này.
---

# Feature 7 — Quản lý xe, tài xế và phân công

Mã chức năng **F07**, Sprint 2, WBS 2.2, dự kiến 16–20/11/2026. Điều phối viên hoặc quản trị hãng quản lý xe và tài xế, phân công phương tiện và người lái; tài xế xem chuyến được giao và cập nhật tiến trình. Các chức năng này thuộc phạm vi hãng của người dùng.

Tài liệu này dùng mã **UC07** cho Feature 7 vì tài liệu dự án đã dùng UC04 cho thông báo Sprint 3. Các mã UC07, US07, AC07, BR07 và TC07 dưới đây là **mã đề xuất để truy vết**. Các TC là kịch bản đề xuất; việc có mã nguồn hoặc báo cáo cũ không chứng minh các TC đã chạy hoặc đạt trên phiên bản hiện tại.

## Use case và user story

| ID | Use case | Tác nhân | User story |
| --- | --- | --- | --- |
| UC07.1 | Quản lý xe và sơ đồ ghế | Admin hãng | US07.1 — Là admin, tôi muốn tạo, xem, sửa và ngừng sử dụng xe cùng sơ đồ ghế để quản lý phương tiện của hãng. |
| UC07.2 | Quản lý tài xế | Admin hãng | US07.2 — Là admin, tôi muốn tạo, xem, sửa và quản lý trạng thái tài xế để kiểm soát người có thể được phân công. |
| UC07.3 | Phân công chuyến | Admin hãng | US07.3 — Là admin, tôi muốn phân công xe và tài xế hợp lệ cho chuyến để tổ chức vận hành mà không trùng lịch. |
| UC07.4 | Nhận và thực hiện chuyến | Tài xế | US07.4 — Là tài xế, tôi muốn xem chuyến được giao, nhận hoặc từ chối và cập nhật tiến trình để báo điều hành. |
| UC07.5 | Cập nhật hành khách | Tài xế | US07.5 — Là tài xế, tôi muốn cập nhật tình trạng đón và trả hành khách trên chuyến đang chạy để theo dõi phục vụ. |

## Quy tắc nghiệp vụ

| ID | Quy tắc | Nguồn đối chiếu |
| --- | --- | --- |
| BR07.1 | Xe thuộc hãng, biển số được chuẩn hóa và không trùng trong cùng hãng. Xe có lịch sử phân công được chuyển sang RETIRED khi xóa. | `VehicleServiceImpl` |
| BR07.2 | Không cấu hình ghế cho xe RETIRED; mã ghế và vị trí ghế không được trùng. Sức chứa phải phù hợp số ghế đã cấu hình. | `VehicleServiceImpl` |
| BR07.3 | Số điện thoại và email tài xế không được trùng tài khoản hiện có; số giấy phép không trùng trong cùng hãng. Tài xế chỉ mở khóa khi tài khoản và membership còn hoạt động. | `CompanyDriverServiceImpl` |
| BR07.4 | Không phân công chuyến đã hoàn thành, hủy hoặc kết thúc sớm. Xe phải ACTIVE, tài xế phải có membership và vai trò DRIVER đang hoạt động trong hãng; hồ sơ bị khóa hoặc không hoạt động không được phân công. | `TripServiceImpl.assignTrip` |
| BR07.5 | Xe và tài xế không được có phân công khác trùng khoảng giờ chuyến. Khi cần chụp sơ đồ ghế cho chuyến, xe phải có sơ đồ và số ghế khớp sức chứa. | `TripServiceImpl`, `TripAssignmentRepository` |
| BR07.6 | Danh sách và chi tiết chuyến yêu cầu membership tài xế đang hoạt động của hãng. Danh sách loại phân công REJECTED và REPLACED; khoảng ngày tùy chọn phải theo thứ tự hợp lệ. | `DriverServiceImpl`, `TripAssignmentRepository` |
| BR07.7 | Chỉ nhận hoặc từ chối chuyến SCHEDULED ở trạng thái phân công phù hợp. Sau khi nhận, có thể chuyển ACCEPTED → PREPARING → ARRIVED; cập nhật lặp cùng trạng thái được chấp nhận. | `DriverServiceImpl` |
| BR07.8 | Tài xế cần nhận phân công trước khi cập nhật chuyến. Chuyến đi theo SCHEDULED → IN_PROGRESS → COMPLETED; thời gian đến thực tế phải sau thời gian đi thực tế. | `DriverServiceImpl` |
| BR07.9 | Chỉ cập nhật hành khách trên chuyến IN_PROGRESS và vé CONFIRMED. WAITING_PICKUP → PICKED_UP hoặc NO_SHOW; PICKED_UP → DROPPED_OFF; cập nhật lặp cùng trạng thái được chấp nhận. | `DriverServiceImpl` |

## Tiêu chí chấp nhận

Mỗi AC gắn trực tiếp với US, BR và TC, giúp lần theo **F07 → UC → US → AC → TC**.

| ID | UC → US | Tiêu chí | BR | TC |
| --- | --- | --- | --- | --- |
| AC07.1 | UC07.1 → US07.1 | Admin tạo và xem xe của hãng; biển số trùng trong hãng bị từ chối. | BR07.1 | TC07.1, TC07.2 |
| AC07.2 | UC07.1 → US07.1 | Admin cấu hình sơ đồ ghế hợp lệ; ghế trùng vị trí hoặc mã bị từ chối. | BR07.2 | TC07.3, TC07.4 |
| AC07.3 | UC07.2 → US07.2 | Admin tạo hồ sơ tài xế và xem lại; thông tin liên hệ trùng bị từ chối. | BR07.3 | TC07.5, TC07.6 |
| AC07.4 | UC07.3 → US07.3 | Phân công xe và tài xế hợp lệ cho chuyến thuộc hãng, trả phân công tương ứng. | BR07.4, BR07.5 | TC07.7 |
| AC07.5 | UC07.3 → US07.3 | Phân công bị từ chối nếu xe hoặc tài xế trùng lịch hay tài xế bị khóa. | BR07.4, BR07.5 | TC07.8, TC07.9 |
| AC07.6 | UC07.4 → US07.4 | Tài xế xem lịch và chi tiết các chuyến được giao; bộ lọc đều có thể bỏ trống. | BR07.6 | TC07.10, TC07.11 |
| AC07.7 | UC07.4 → US07.4 | Tài xế nhận chuyến SCHEDULED, cập nhật PREPARING rồi ARRIVED; chuyển tắt trái quy tắc bị từ chối. | BR07.7 | TC07.12, TC07.13 |
| AC07.8 | UC07.4 → US07.4 | Tài xế đã nhận lệnh cho chuyến bắt đầu và hoàn thành theo thứ tự hợp lệ. | BR07.8 | TC07.14, TC07.15 |
| AC07.9 | UC07.5 → US07.5 | Tài xế cập nhật vé xác nhận đang chờ đón sang đã đón và đã trả khi chuyến đang chạy. | BR07.9 | TC07.16, TC07.17 |

## Test case và truy vết ngược

Tiền điều kiện chung: có hãng A hoạt động, admin A và tài xế A có quyền hợp lệ; tạo dữ liệu riêng cho từng ca. Với thao tác tài xế, tài xế A được phân công chuyến thuộc A. Dùng token tương ứng. Kết quả dưới đây là kỳ vọng để kiểm thử, chưa phải kết quả chạy.

| TC | Các bước và dữ liệu | Kết quả kỳ vọng | Truy vết ngược AC → US → BR |
| --- | --- | --- | --- |
| TC07.1 | Admin A gọi POST `/api/v1/bus-companies/{A}/vehicles` với biển số mới, dữ liệu hợp lệ; GET xe vừa tạo. | Tạo thành công, GET trả xe thuộc A với biển số chuẩn hóa. | AC07.1 → US07.1 → BR07.1 |
| TC07.2 | Tạo hai xe trong A có cùng biển số sau chuẩn hóa. | Yêu cầu thứ hai bị từ chối 409, không tạo xe trùng. | AC07.1 → US07.1 → BR07.1 |
| TC07.3 | PUT `/api/v1/bus-companies/{A}/vehicles/{vehicle_id}/seats` với sơ đồ hợp lệ, mã và vị trí khác nhau; GET lại. | Lưu thành công và GET trả các ghế đã cấu hình. | AC07.2 → US07.1 → BR07.2 |
| TC07.4 | PUT sơ đồ chứa hai ghế trùng mã hoặc trùng tọa độ. | HTTP 400, sơ đồ cũ không bị thay bởi dữ liệu không hợp lệ. | AC07.2 → US07.1 → BR07.2 |
| TC07.5 | Admin A POST `/api/v1/bus-companies/{A}/drivers` với số điện thoại và email mới, rồi GET chi tiết. | Tạo thành công, chi tiết trả hồ sơ tài xế thuộc A. | AC07.3 → US07.2 → BR07.3 |
| TC07.6 | Admin A tạo tài xế với số điện thoại đã đăng ký. | HTTP 409; không tạo thêm tài khoản trùng. | AC07.3 → US07.2 → BR07.3 |
| TC07.7 | Dùng chuyến chưa kết thúc, xe ACTIVE có sơ đồ ghế hợp lệ và tài xế ACTIVE cùng hãng, lịch không trùng; PUT `/api/v1/bus-companies/{A}/trips/{trip_id}/assignments`. | Phân công được lưu và trả xe, tài xế đã chọn. | AC07.4 → US07.3 → BR07.4, BR07.5 |
| TC07.8 | Phân công cùng xe cho hai chuyến có khoảng giờ giao nhau. | Yêu cầu phân công thứ hai trả 409, phân công đầu vẫn được giữ. | AC07.5 → US07.3 → BR07.5 |
| TC07.9 | Khóa hồ sơ tài xế A rồi thử phân công tài xế đó vào chuyến hợp lệ. | HTTP 409, không tạo phân công mới. | AC07.5 → US07.3 → BR07.4 |
| TC07.10 | Tài xế A gọi GET `/api/v1/me/driver/trips` không truyền `from`, `to`, `status`. | HTTP 200, chỉ trả lịch phù hợp; loại phân công REJECTED/REPLACED. | AC07.6 → US07.4 → BR07.6 |
| TC07.11 | Tài xế A gọi GET chi tiết chuyến không được giao cho mình. | HTTP 404, không lộ chi tiết chuyến người khác. | AC07.6 → US07.4 → BR07.6 |
| TC07.12 | Với chuyến SCHEDULED và phân công ASSIGNED, POST `/driver/trips/{trip_id}/accept`, rồi PATCH `/assignment-status` lần lượt PREPARING, ARRIVED. | Các thao tác thành công; trạng thái cuối ARRIVED. | AC07.7 → US07.4 → BR07.7 |
| TC07.13 | Sau khi nhận chuyến, PATCH phân công từ ACCEPTED thẳng sang ARRIVED. | HTTP 409; phân công giữ ACCEPTED. | AC07.7 → US07.4 → BR07.7 |
| TC07.14 | Sau khi đã nhận chuyến SCHEDULED, PATCH `/driver/trips/{trip_id}/status` sang IN_PROGRESS, sau đó COMPLETED với giờ đến sau giờ đi. | Hai yêu cầu thành công, chuyến và phân công cuối cùng COMPLETED. | AC07.8 → US07.4 → BR07.8 |
| TC07.15 | Với chuyến SCHEDULED chưa bắt đầu, thử cập nhật thẳng COMPLETED. | HTTP 409, trạng thái chuyến không thay đổi. | AC07.8 → US07.4 → BR07.8 |
| TC07.16 | Trên chuyến IN_PROGRESS, với vé CONFIRMED đang WAITING_PICKUP, PATCH `/driver/trips/{trip_id}/passengers/{ticket_id}/status` lần lượt PICKED_UP, DROPPED_OFF. | Hai yêu cầu thành công; hành khách cuối cùng DROPPED_OFF. | AC07.9 → US07.5 → BR07.9 |
| TC07.17 | Thử cập nhật hành khách sang DROPPED_OFF khi vé đang WAITING_PICKUP. | HTTP 409, trạng thái hành khách không thay đổi. | AC07.9 → US07.5 → BR07.9 |

Các đường dẫn `/driver/...` trong TC là phần sau tiền tố `/api/v1/me`. Mỗi TC phải chạy trên dữ liệu riêng, kiểm tra cả phản hồi và trạng thái được lưu khi thao tác bị từ chối.

## Nguồn và tình trạng bằng chứng

- `src/main/java/com/example/Vi_vu_Viet/Controller/Trip/VehicleController.java`, `CompanyDriverController.java`, `TripManagementController.java`, `DriverController.java` và các service tương ứng xác định API và quy tắc hiện có.
- `scripts/company-driver-api-report.md` ghi một lần kiểm thử PostgreSQL ngày 12/11/2026, 163/166 ca đạt; nhóm assignment 5/5, status 7/7. Báo cáo này không ánh xạ trực tiếp sang các TC07 ở trên và không chứng minh kết quả hiện tại.
- Việc xác nhận đầy đủ phạm vi UI tài xế và nghiệm thu Sprint 2 cần đối chiếu riêng với frontend và kết quả thực thi của nhóm.
