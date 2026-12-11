# Nhánh `feat/s2-booking-seats` (PR #10 — Sprint 2 / WBS `2.1.2`)

**Mục tiêu nhánh:** Nghiệp vụ Đặt vé, khóa ghế Pessimistic Lock, Strategy 7 bộ lọc & API Khách hàng

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `37cb9ee` | **Vũ Hoàng Dương** | feat(booking): add Booking, Ticket, TripSeat & TicketCollection entities/repos |
| `2ffee38` | **Vũ Hoàng Dương** | feat(booking): implement Strategy pattern for 7 booking view filters |
| `015c312` | **Phạm Quốc Anh** | feat(booking): implement Customer create/list/cancel booking & seat lock APIs |
| `83370cc` | **Phạm Quốc Anh** | feat(booking): implement Company 1-API booking board & detail APIs |
| `db2117b` | **Phạm Quốc Anh** | feat(customer): implement Company Customer list & booking history APIs |

### Các file chính được thêm / cập nhật

- `src/main/java/com/example/vivuviet/controller/company/CompanyBookingController.java`
- `src/main/java/com/example/vivuviet/controller/company/CompanyCustomerController.java`
- `src/main/java/com/example/vivuviet/controller/customer/CustomerBookingController.java`
- `src/main/java/com/example/vivuviet/dto/request/booking/CancelBookingRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/booking/CreateBookingRequest.java`
- `src/main/java/com/example/vivuviet/dto/response/booking/BookingResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/booking/CompanyBookingDetailResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/booking/CompanyBookingListResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/booking/TicketResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/customer/CompanyCustomerDetailResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/customer/CompanyCustomerResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/trip/TripSeatResponse.java`
- `src/main/java/com/example/vivuviet/entity/booking/Booking.java`
- `src/main/java/com/example/vivuviet/entity/booking/Ticket.java`
- `src/main/java/com/example/vivuviet/entity/booking/TicketCollection.java`
- `src/main/java/com/example/vivuviet/entity/booking/TripSeat.java`
- `src/main/java/com/example/vivuviet/repository/booking/BookingRepository.java`
- `src/main/java/com/example/vivuviet/repository/booking/TicketCollectionRepository.java`
- `src/main/java/com/example/vivuviet/repository/booking/TicketRepository.java`
- `src/main/java/com/example/vivuviet/repository/booking/TripSeatRepository.java`
- `src/main/java/com/example/vivuviet/service/booking/BookingService.java`
- `src/main/java/com/example/vivuviet/service/booking/BookingServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/customer/CompanyCustomerService.java`
- `src/main/java/com/example/vivuviet/service/customer/CompanyCustomerServiceImpl.java`
- `src/main/java/com/example/vivuviet/strategy/booking/BookingViewFilterRegistry.java`
- `src/main/java/com/example/vivuviet/strategy/booking/BookingViewFilterStrategies.java`
- `src/main/java/com/example/vivuviet/strategy/booking/BookingViewFilterStrategy.java`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Vũ Hoàng Dương** | `vuhoangduong3005@gmail.com` | `37cb9ee`: feat(booking): add Booking, Ticket, TripSeat & TicketCollection entities/repos<br>`2ffee38`: feat(booking): implement Strategy pattern for 7 booking view filters |
| **Phạm Quốc Anh** | `phamquocanh149hl@gmail.com` | `015c312`: feat(booking): implement Customer create/list/cancel booking & seat lock APIs<br>`83370cc`: feat(booking): implement Company 1-API booking board & detail APIs<br>`db2117b`: feat(customer): implement Company Customer list & booking history APIs |
