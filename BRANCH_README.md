# Nhánh `feat/s3-dashboard-admin-incidents` (PR #16 — Sprint 3 / WBS `3.1.1`)

**Mục tiêu nhánh:** Dashboard tổng quan 1-API, Doanh thu, Quản lý Admin Anti-Lockout & Xử lý sự cố (V8)

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `75bc02b` | **Lại Quốc Minh** | feat(dashboard): implement 1-API Dashboard overview with KPI & account stats |
| `82971b3` | **Lại Quốc Minh** | feat(revenue): implement Revenue overview, daily series & route breakdown APIs |
| `ee2826e` | **Đỗ Lê Hoàng** | feat(admin): implement Company Admin CRUD, anti-lockout & password reset APIs |
| `b34b702` | **Lại Quốc Minh** | feat(db): add V8 migration extending trip_incidents handling columns |
| `8938d01` | **Đỗ Lê Hoàng** | feat(incident): implement Company Incident list, start-handling & resolve APIs |

### Các file chính được thêm / cập nhật

- `src/main/java/com/example/vivuviet/controller/company/CompanyAdminController.java`
- `src/main/java/com/example/vivuviet/controller/company/CompanyIncidentController.java`
- `src/main/java/com/example/vivuviet/controller/company/DashboardController.java`
- `src/main/java/com/example/vivuviet/controller/company/RevenueController.java`
- `src/main/java/com/example/vivuviet/dto/request/admin/CreateCompanyAdminRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/admin/ResetCompanyAdminPasswordRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/admin/UpdateCompanyAdminRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/admin/UpdateCompanyAdminStatusRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/trip/ResolveIncidentRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/trip/StartIncidentHandlingRequest.java`
- `src/main/java/com/example/vivuviet/dto/response/admin/CompanyAdminCredentialResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/admin/CompanyAdminListResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/admin/CompanyAdminResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/dashboard/DashboardOverviewResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/dashboard/RevenueOverviewResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/trip/TripIncidentResponse.java`
- `src/main/java/com/example/vivuviet/service/admin/CompanyAdminService.java`
- `src/main/java/com/example/vivuviet/service/admin/CompanyAdminServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/dashboard/DashboardService.java`
- `src/main/java/com/example/vivuviet/service/dashboard/DashboardServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/dashboard/RevenueService.java`
- `src/main/java/com/example/vivuviet/service/dashboard/RevenueServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/trip/CompanyIncidentService.java`
- `src/main/java/com/example/vivuviet/service/trip/impl/CompanyIncidentServiceImpl.java`
- `src/main/resources/db/migration/V8__extend_trip_incidents_handling.sql`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Lại Quốc Minh** | `laiminh942@gmail.com` | `75bc02b`: feat(dashboard): implement 1-API Dashboard overview with KPI & account stats<br>`82971b3`: feat(revenue): implement Revenue overview, daily series & route breakdown APIs<br>`b34b702`: feat(db): add V8 migration extending trip_incidents handling columns |
| **Đỗ Lê Hoàng** | `dolehoag6a.td@gmail.com` | `ee2826e`: feat(admin): implement Company Admin CRUD, anti-lockout & password reset APIs<br>`8938d01`: feat(incident): implement Company Incident list, start-handling & resolve APIs |
