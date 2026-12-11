# Nhánh `feat/s1-routes-trips` (PR #6 — Sprint 1 / WBS `1.4.1`)

**Mục tiêu nhánh:** Quản lý Khu vực, Tuyến đường, Chuyến xe, tìm kiếm công khai, Strategy giá & Observer

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `568cd18` | **Phạm Quốc Anh** | feat(area): implement Area entity, repository, service & lookup API |
| `ec0e4da` | **Phạm Quốc Anh** | feat(route): implement Route entity, repository, service & CRUD API |
| `7f3afe5` | **Vũ Hoàng Dương** | feat(trip): add Trip entity, fare Strategy pattern & Observer trip history events |
| `6354ae3` | **Vũ Hoàng Dương** | feat(trip): implement Company Trip CRUD & Public Trip Search APIs |

### Các file chính được thêm / cập nhật

- `src/main/java/com/example/vivuviet/controller/common/AreaController.java`
- `src/main/java/com/example/vivuviet/controller/company/CompanyTripController.java`
- `src/main/java/com/example/vivuviet/controller/company/RouteController.java`
- `src/main/java/com/example/vivuviet/controller/customer/PublicTripController.java`
- `src/main/java/com/example/vivuviet/dto/request/route/CreateRouteRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/route/UpdateRouteRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/trip/CancelTripRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/trip/CreateTripRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/trip/UpdateTripRequest.java`
- `src/main/java/com/example/vivuviet/dto/response/route/AreaResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/route/RouteResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/trip/TripDetailResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/trip/TripFormOptionsResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/trip/TripResponse.java`
- `src/main/java/com/example/vivuviet/entity/route/Area.java`
- `src/main/java/com/example/vivuviet/entity/route/Route.java`
- `src/main/java/com/example/vivuviet/entity/trip/Trip.java`
- `src/main/java/com/example/vivuviet/entity/trip/TripHistoryEvent.java`
- `src/main/java/com/example/vivuviet/event/TripHistoryEventListener.java`
- `src/main/java/com/example/vivuviet/event/TripStateChangedEvent.java`
- `src/main/java/com/example/vivuviet/repository/route/AreaRepository.java`
- `src/main/java/com/example/vivuviet/repository/route/RouteRepository.java`
- `src/main/java/com/example/vivuviet/repository/trip/TripHistoryEventRepository.java`
- `src/main/java/com/example/vivuviet/repository/trip/TripRepository.java`
- `src/main/java/com/example/vivuviet/service/route/AreaService.java`
- `src/main/java/com/example/vivuviet/service/route/RouteService.java`
- `src/main/java/com/example/vivuviet/service/route/impl/AreaServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/route/impl/RouteServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/trip/TripService.java`
- `src/main/java/com/example/vivuviet/service/trip/impl/TripServiceImpl.java`
- `src/main/java/com/example/vivuviet/strategy/pricing/FarePricingStrategy.java`
- `src/main/java/com/example/vivuviet/strategy/pricing/HolidaySurchargeFareStrategy.java`
- `src/main/java/com/example/vivuviet/strategy/pricing/TripFarePricingStrategy.java`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Phạm Quốc Anh** | `phamquocanh149hl@gmail.com` | `568cd18`: feat(area): implement Area entity, repository, service & lookup API<br>`ec0e4da`: feat(route): implement Route entity, repository, service & CRUD API |
| **Vũ Hoàng Dương** | `vuhoangduong3005@gmail.com` | `7f3afe5`: feat(trip): add Trip entity, fare Strategy pattern & Observer trip history events<br>`6354ae3`: feat(trip): implement Company Trip CRUD & Public Trip Search APIs |
