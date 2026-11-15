---
name: feature-06-booking
description: Đặc tả và truy vết đặt vé, quản lý ghế, xác nhận, hủy và lịch sử đặt vé của Vi Vu Việt trong Sprint 2.
---

# Feature 6 — Đặt vé và quản lý chỗ ngồi

Sử dụng đặc tả này khi phân tích, phát triển hoặc kiểm thử hành trình chọn ghế, giữ chỗ, xác nhận, hủy và tra cứu đặt vé. Nguồn phạm vi là kế hoạch Sprint 2 mục 2.1 và tài liệu `user-stories.md` của dự án. Các hành vi backend được đối chiếu với `BookingController`, `BookingServiceImpl`, `PublicTripController` và `CreateBookingRequest` trong repo backend.

**Danh tính và trạng thái:** Feature 6, UC03, US-03.1 và US-03.2 giữ theo tài liệu nhóm. Các mã chức năng F06, UC con, AC, BR và TC bên dưới là mã đề xuất để truy vết, không thay thế mã nguồn đã có. TC là kịch bản đề xuất, chưa khẳng định đã chạy hoặc đã đạt. Trạng thái hoàn thành feature theo bảng Sprint không xác nhận từng TC.

**Phạm vi:** khách hàng tra cứu ghế của chuyến đang bán, tạo đơn giữ ghế, xác nhận hoặc hủy đơn của mình và xem lịch sử. Admin có chức năng quản lý đơn đặt vé riêng; đặc tả dưới đây tập trung vào hành trình khách hàng được yêu cầu ở Sprint 2.

## Danh mục chức năng và use case

| Chức năng | Use case | Tác nhân | Tiền điều kiện | Kết quả |
| --- | --- | --- | --- | --- |
| F06-01 Xem và chọn ghế | UC03-01 | Khách | Chuyến công khai đang bán, còn ghế thuộc chuyến | Danh sách ghế phản ánh trạng thái còn trống |
| F06-02 Tạo đơn giữ chỗ | UC03-02 | Khách đã đăng nhập với quyền CUSTOMER | Chuyến SCHEDULED, OPEN; hãng hoạt động, còn trong hạn đặt và giá dương | Tạo đơn và vé HOLDING |
| F06-03 Xác nhận | UC03-03 | Chủ đơn | Đơn HOLDING còn hạn hoặc đã CONFIRMED | Đơn và các vé CONFIRMED |
| F06-04 Hủy | UC03-04 | Chủ đơn | Đơn HOLDING còn hạn, CONFIRMED hoặc đã CANCELLED | Đơn và các vé CANCELLED |
| F06-05 Lịch sử và chi tiết | UC03-05 | Khách đã đăng nhập | Có hoặc không có đơn của khách | Trả dữ liệu của chủ tài khoản, không lộ đơn người khác |

## User stories, acceptance criteria và quy tắc

### US-03.1 — API giữ chỗ, xác nhận và hủy vé

Là khách hàng, tôi muốn chọn ghế, giữ chỗ, xác nhận hoặc hủy đơn để có chỗ trên chuyến và không bị trùng ghế. Story liên hệ UC03-01 đến UC03-04.

| AC | Điều kiện chấp nhận | Quy tắc | TC |
| --- | --- | --- | --- |
| AC-03.1-01 | Ghế thuộc chuyến đang bán hiển thị trạng thái còn trống theo vé đang chiếm ghế. | BR-03-01, BR-03-02 | TC-03-01, TC-03-02 |
| AC-03.1-02 | Đơn hợp lệ tạo một vé mỗi hành khách, giữ ghế 5 phút và lưu tổng giá bằng giá tuyến nhân số khách. | BR-03-01, BR-03-03, BR-03-04 | TC-03-03 |
| AC-03.1-03 | Không nhận danh sách hành khách sai, ghế trùng, ghế của chuyến khác hoặc ghế đang bị chiếm. | BR-03-02, BR-03-03 | TC-03-04, TC-03-05, TC-03-06 |
| AC-03.1-04 | Hai yêu cầu đặt cùng ghế không cùng thành công; chuyến hết hạn nhận đặt bị từ chối. | BR-03-01, BR-03-02 | TC-03-07, TC-03-08 |
| AC-03.1-05 | Chủ đơn xác nhận trong thời hạn; đơn và vé chuyển CONFIRMED, gửi lại yêu cầu xác nhận trả thành công. | BR-03-04, BR-03-05 | TC-03-09 |
| AC-03.1-06 | Giữ chỗ hết hạn không thể xác nhận hoặc hủy; hệ thống cập nhật EXPIRED và ghế được tính lại là trống. | BR-03-02, BR-03-04 | TC-03-10 |
| AC-03.1-07 | Chủ đơn hủy đơn đủ điều kiện; đơn và vé CANCELLED, ghế không còn bị đơn đó chiếm; hủy lại trả thành công. | BR-03-02, BR-03-06 | TC-03-11 |

### US-03.2 — Giao diện chọn ghế, đặt vé và lịch sử

Là khách hàng, tôi muốn chọn ghế, nhập thông tin hành khách và đón/trả, theo dõi và hủy đơn của mình để chủ động quản lý hành trình. Story liên hệ UC03-01, UC03-02, UC03-04 và UC03-05.

| AC | Điều kiện chấp nhận | Quy tắc | TC |
| --- | --- | --- | --- |
| AC-03.2-01 | Giao diện lấy ghế và tình trạng từ API, cho nhập liên hệ và thông tin từng hành khách; thể hiện lỗi ghế không hợp lệ hoặc không còn trống. | BR-03-02, BR-03-03 | TC-03-12 |
| AC-03.2-02 | Lịch sử, chi tiết và thao tác trên đơn bị giới hạn theo người đăng nhập; truy cập ID đơn của người khác trả 404. | BR-03-07 | TC-03-13 |
| AC-03.2-03 | Danh sách hỗ trợ lọc, phân trang và sắp xếp mới nhất; chi tiết hiển thị ghế, hành khách, điểm đón/trả và giá đã lưu. | BR-03-08, BR-03-09 | TC-03-14 |

## Business rules

| BR | Quy tắc | Nguồn và liên hệ |
| --- | --- | --- |
| BR-03-01 | Chỉ tạo đơn cho chuyến SCHEDULED đang OPEN của hãng ACTIVE, trước giờ ngừng đặt và trước giờ khởi hành; giá tuyến phải lớn hơn 0. | `BookingServiceImpl.createBooking`; US-03.1 |
| BR-03-02 | Vé HOLDING còn hạn hoặc CONFIRMED chiếm ghế. Khi lấy ghế hoặc tạo đơn, backend xử lý các lượt giữ quá hạn trước khi xét ghế. Tạo đơn khóa chuyến để bảo vệ thao tác cạnh tranh. | `createBooking`, `getAvailableSeats`, `expireHolds`; US-03.1, US-03.2 |
| BR-03-03 | Mỗi đơn có 1–8 hành khách; mỗi hành khách có ghế riêng thuộc đúng chuyến, tên, địa chỉ đón/trả; liên hệ có tên và điện thoại. Email liên hệ là tùy chọn hợp lệ. | `CreateBookingRequest`, `createBooking`; US-03.1, US-03.2 |
| BR-03-04 | Đơn mới HOLDING trong 5 phút; tổng giá VND bằng giá vé tuyến lúc tạo nhân số hành khách và giá được lưu trên từng vé. Khi hết hạn, đơn và vé chuyển EXPIRED. | `HOLD_MINUTES`, `createBooking`, `expireBooking`; US-03.1 |
| BR-03-05 | Xác nhận HOLDING còn hạn thành CONFIRMED; CONFIRMED được xác nhận lại không tạo trạng thái khác. EXPIRED và trạng thái khác không cho xác nhận. | `confirmBooking`; US-03.1 |
| BR-03-06 | Hủy đơn HOLDING còn hạn hoặc CONFIRMED thành CANCELLED và cập nhật vé. CANCELLED trả lại đơn khi hủy lặp; EXPIRED và trạng thái không được phép trả xung đột. | `cancelBooking`; US-03.1, US-03.2 |
| BR-03-07 | Endpoint đặt vé yêu cầu quyền CUSTOMER; truy xuất, xác nhận và hủy tìm theo cả ID đơn lẫn ID chủ tài khoản. | `BookingController`, `getOwnedBooking`; US-03.2 |
| BR-03-08 | Lịch sử lọc theo status, routeId, q; page bắt đầu từ 0, size từ 1–100, q tối đa 200 ký tự; đơn quá hạn được thể hiện EXPIRED. | `getMyBookings`; US-03.2 |
| BR-03-09 | Chi tiết vé dùng giá đã lưu trên vé, thông tin hành khách, nhãn ghế và địa chỉ đón/trả. | `toBookingResponse`, `toTicketResponse`; US-03.2 |

## Test cases và truy vết ngược

**Thiết lập chung:** tạo hãng ACTIVE, tuyến giá 200.000 VND, chuyến SCHEDULED/OPEN có giờ khởi hành và cutoff tương lai, ghế A1 và A2, hai tài khoản CUSTOMER A/B. Đăng nhập lấy token; chỉ dùng ID thật từ API. Dữ liệu mỗi TC phải độc lập. Endpoint GET ghế là `/api/v1/trips/{trip_id}/seats`; tạo đơn POST `/api/v1/me/bookings`, dùng body bao `wsRequest` chứa `tripId`, `contactName`, `contactPhone`, `passengers[]` với `passengerName`, `pickupAddress`, `dropoffAddress`, `seatId`. Confirm/cancel POST `/api/v1/me/bookings/{booking_id}/confirm` hoặc `/cancel`.

| TC | Các bước và kết quả mong đợi | Truy vết ngược |
| --- | --- | --- |
| TC-03-01 | GET ghế chuyến chưa có vé; A1/A2 trả `available=true`. | AC-03.1-01 → US-03.1 → BR-03-01, BR-03-02 |
| TC-03-02 | A giữ A1 còn hạn hoặc đã xác nhận; GET ghế thấy A1 `available=false`, A2 vẫn true. | AC-03.1-01 → US-03.1 → BR-03-02 |
| TC-03-03 | A gửi đơn hai hành khách A1/A2 hợp lệ; HTTP 200, đơn/vé HOLDING, hai vé, tổng 400.000 VND, hạn giữ sau thời điểm tạo khoảng 5 phút. | AC-03.1-02 → US-03.1 → BR-03-01, BR-03-03, BR-03-04 |
| TC-03-04 | Gửi 0 hoặc 9 hành khách, thiếu liên hệ hoặc điểm đón/trả; HTTP 400, không tạo đơn. | AC-03.1-03 → US-03.1 → BR-03-03 |
| TC-03-05 | Gửi hai hành khách cùng A1, hoặc chọn ghế của chuyến khác; HTTP 400, không giữ ghế. | AC-03.1-03 → US-03.1 → BR-03-03 |
| TC-03-06 | A đã giữ A1 còn hạn; B đặt A1; HTTP 409, không có đơn mới chiếm A1. | AC-03.1-03 → US-03.1 → BR-03-02 |
| TC-03-07 | Đồng thời cho A và B tạo đơn ghế A1; đúng một yêu cầu thành công, yêu cầu còn lại 409, không có hai vé còn hiệu lực cùng ghế. | AC-03.1-04 → US-03.1 → BR-03-02 |
| TC-03-08 | Đặt chuyến đã qua cutoff nhưng vẫn SCHEDULED/OPEN; HTTP 409, không tạo đơn. | AC-03.1-04 → US-03.1 → BR-03-01 |
| TC-03-09 | A xác nhận đơn HOLDING còn hạn hai lần; cả hai HTTP 200, đơn và vé CONFIRMED, không tạo vé trùng. | AC-03.1-05 → US-03.1 → BR-03-04, BR-03-05 |
| TC-03-10 | Cho đơn HOLDING hết hạn 5 phút, gọi confirm hoặc cancel; HTTP 409, đơn/vé EXPIRED; GET ghế cho thấy ghế sẵn sàng. | AC-03.1-06 → US-03.1 → BR-03-02, BR-03-04 |
| TC-03-11 | A hủy đơn CONFIRMED, hủy lại, rồi GET ghế; hai lần hủy HTTP 200, đơn/vé CANCELLED, ghế sẵn sàng nếu không có đơn khác chiếm. | AC-03.1-07 → US-03.1 → BR-03-02, BR-03-06 |
| TC-03-12 | Mở giao diện chọn chuyến, chọn A1, nhập hành khách và đón/trả, tạo đơn; kiểm tra ghế và dữ liệu đơn hiển thị đúng. Dùng ghế đã bị B giữ và gửi lại; giao diện thông báo lỗi từ API. | AC-03.2-01 → US-03.2 → BR-03-02, BR-03-03 |
| TC-03-13 | A có đơn, B gọi chi tiết, confirm và cancel theo ID của A; từng yêu cầu trả 404, danh sách của B không chứa đơn của A. | AC-03.2-02 → US-03.2 → BR-03-07 |
| TC-03-14 | A có hai đơn tạo khác thời điểm; GET danh sách theo status/routeId và page=0,size=1; đơn mới nhất xuất hiện đầu. Đổi giá tuyến sau khi đặt, GET chi tiết vẫn hiển thị giá đã lưu cùng ghế và điểm đón/trả. | AC-03.2-03 → US-03.2 → BR-03-08, BR-03-09 |

## Đối chiếu kiểm thử hiện có

`src/test/java/com/example/Vi_vu_Viet/CustomerApiTests.java` có các test `bookingPagesAreOrderedAndRestrictedToCurrentCustomer`, `filtersIncludeExpiredHoldsBeforePaginationAndCombineWithRouteAndQuery`, `ticketDetailContainsDisplayDataAndPreservesBookedFare`. Chúng hỗ trợ kiểm tra một phần AC-03.2-02 và AC-03.2-03, không chứng minh đã chạy các TC ở trên. Luồng tạo, cạnh tranh, xác nhận, hủy và giao diện cần kết quả kiểm thử riêng.
