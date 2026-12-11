# Nhánh `feat/s2-vehicles-drivers-dispatch` (PR #13 — Sprint 2 / WBS `2.2.2`)

**Mục tiêu nhánh:** Quản lý Xe, Tài xế, Phân công chuyến chống trùng lịch & API App Tài xế

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `aca43d3` | **Lại Quốc Minh** | feat(vehicle): add Vehicle, SeatLayout & VehicleDocument entities/repos |
| `f1abc9a` | **Lại Quốc Minh** | feat(vehicle): implement Vehicle CRUD, seat layout config & documents APIs |
| `2fdcebd` | **Đỗ Lê Hoàng** | feat(driver): add DriverProfile, TripDriver/VehicleAssignment & TripIncident entities/repos |
| `fdc4805` | **Đỗ Lê Hoàng** | feat(driver): implement Company Driver CRUD, status & password reset APIs |
| `43fc2a4` | **Đỗ Lê Hoàng** | feat(dispatch): implement trip vehicle/driver assignment & conflict check APIs |
| `d9bbecb` | **Lại Quốc Minh** | feat(driver-app): implement Driver app APIs (trips, vehicle, boarding, payment, incident) |

### Các file chính được thêm / cập nhật

- `src/main/java/com/example/vivuviet/controller/company/CompanyDriverController.java`
- `src/main/java/com/example/vivuviet/controller/company/CompanyVehicleController.java`
- `src/main/java/com/example/vivuviet/controller/driver/DriverController.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/CollectPaymentRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/CreateCompanyDriverRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/CreateIncidentRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/RejectTripRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/ResetCompanyDriverPasswordRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/UpdateAssignmentStatusRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/UpdateCompanyDriverRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/UpdateCompanyDriverStatusRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/UpdateDriverProfileRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/UpdatePassengerStatusRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/driver/UpdateTripStatusRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/trip/AssignTripRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/vehicle/ConfigureVehicleSeatsRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/vehicle/CreateVehicleRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/vehicle/UpdateVehicleRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/vehicle/VehicleDocumentRequest.java`
- `src/main/java/com/example/vivuviet/dto/response/driver/CompanyDriverCredentialResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/driver/CompanyDriverDetailResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/driver/CompanyDriverResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/driver/DriverTripResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/driver/DriverVehicleOverviewResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/vehicle/VehicleDetailResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/vehicle/VehicleDocumentResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/vehicle/VehicleListResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/vehicle/VehicleResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/vehicle/VehicleSeatLayoutResponse.java`
- `src/main/java/com/example/vivuviet/entity/company/DriverProfile.java`
- `src/main/java/com/example/vivuviet/entity/trip/TripDriverAssignment.java`
- `src/main/java/com/example/vivuviet/entity/trip/TripIncident.java`
- `src/main/java/com/example/vivuviet/entity/trip/TripVehicleAssignment.java`
- `src/main/java/com/example/vivuviet/entity/vehicle/SeatLayout.java`
- `src/main/java/com/example/vivuviet/entity/vehicle/SeatLayoutSeat.java`
- `src/main/java/com/example/vivuviet/entity/vehicle/Vehicle.java`
- `src/main/java/com/example/vivuviet/entity/vehicle/VehicleDocument.java`
- `src/main/java/com/example/vivuviet/repository/company/DriverProfileRepository.java`
- `src/main/java/com/example/vivuviet/repository/trip/TripDriverAssignmentRepository.java`
- `src/main/java/com/example/vivuviet/repository/trip/TripIncidentRepository.java`
- `src/main/java/com/example/vivuviet/repository/trip/TripVehicleAssignmentRepository.java`
- `src/main/java/com/example/vivuviet/repository/vehicle/SeatLayoutRepository.java`
- `src/main/java/com/example/vivuviet/repository/vehicle/SeatLayoutSeatRepository.java`
- `src/main/java/com/example/vivuviet/repository/vehicle/VehicleDocumentRepository.java`
- `src/main/java/com/example/vivuviet/repository/vehicle/VehicleRepository.java`
- `src/main/java/com/example/vivuviet/service/driver/CompanyDriverService.java`
- `src/main/java/com/example/vivuviet/service/driver/CompanyDriverServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/driver/DriverService.java`
- `src/main/java/com/example/vivuviet/service/driver/DriverServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/vehicle/VehicleService.java`
- `src/main/java/com/example/vivuviet/service/vehicle/VehicleServiceImpl.java`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Lại Quốc Minh** | `laiminh942@gmail.com` | `aca43d3`: feat(vehicle): add Vehicle, SeatLayout & VehicleDocument entities/repos<br>`f1abc9a`: feat(vehicle): implement Vehicle CRUD, seat layout config & documents APIs<br>`d9bbecb`: feat(driver-app): implement Driver app APIs (trips, vehicle, boarding, payment, incident) |
| **Đỗ Lê Hoàng** | `dolehoag6a.td@gmail.com` | `2fdcebd`: feat(driver): add DriverProfile, TripDriver/VehicleAssignment & TripIncident entities/repos<br>`fdc4805`: feat(driver): implement Company Driver CRUD, status & password reset APIs<br>`43fc2a4`: feat(dispatch): implement trip vehicle/driver assignment & conflict check APIs |
