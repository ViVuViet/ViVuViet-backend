# Báo Cáo Thực Thi Kiểm Thử (Test Execution Report)

- **Ngày thực thi:** 10/12/2026
- **Môi trường:** Java 17/21, Spring Boot 4.1.2, Hibernate 7.4, PostgreSQL 16 (Docker) & H2 PG-compatibility (Surefire)
- **Lệnh kiểm chứng:** `./mvnw test -B`

---

## 1. Kết quả Kiểm thử Tự động (Maven Surefire)

| # | Test Suite | Loại | Số ca (`@Test`) | Pass | Fail | Error | Skipped |
|---|---|---|---:|---:|---:|---:|---:|
| 1 | `NormalizationUtilsTest` | Unit | 7 | 7 | 0 | 0 | 0 |
| 2 | `JwtServiceTest` | Unit | 7 | 7 | 0 | 0 | 0 |
| 3 | `FarePricingStrategyTest` | Unit | 2 | 2 | 0 | 0 | 0 |
| 4 | `BookingViewFilterRegistryTest` | Unit | 8 | 8 | 0 | 0 | 0 |
| 5 | `TripHistoryEventListenerTest` | Unit | 2 | 2 | 0 | 0 | 0 |
| 6 | `GlobalExceptionHandlerTest` | Unit | 3 | 3 | 0 | 0 | 0 |
| 7 | `ViVuVietApplicationTests` | Smoke / Context | 1 | 1 | 0 | 0 | 0 |
| 8 | `AuthAndTripIntegrationTests` | Integration (Sprint 1) | 1 | 1 | 0 | 0 | 0 |
| 9 | `Sprint2BookingDriverDashboardTests` | Integration (Sprint 2 + Concurrency) | 1 | 1 | 0 | 0 | 0 |
| 10 | `Sprint3AdminAndIncidentIntegrationTests` | Integration (Sprint 3) | 1 | 1 | 0 | 0 | 0 |
| | **TỔNG CỘNG** | **10 Test Suites** | **33** | **33 (100%)** | **0** | **0** | **0** |

---

## 2. Kết quả Kiểm thử Tích hợp Live (Docker PostgreSQL 16 + 3 Frontend)

| Hạng mục | Kết quả | Ghi chú |
|---|---|---|
| Flyway `V1..V8` trên PostgreSQL 16 sạch | **PASS** | 22 bảng, 5 triggers, 1 partial unique index tạo không lỗi |
| Hibernate `spring.jpa.hibernate.ddl-auto=validate` | **PASS** | 100% Entity khớp schema SQL |
| Admin FE (`nmcnpm-admin`) — 8/8 màn hình | **PASS** | Dashboard 1-API, Doanh thu 1-API, Tuyến, Chuyến + Sự cố (`OPEN → IN_PROGRESS → RESOLVED`), Đặt vé, Xe, Tài xế, Khách hàng |
| Customer FE (`nmcnpm`) — Tìm chuyến & Đặt vé | **PASS** | Khớp query params camelCase & luồng đặt/hủy vé |
| Driver FE (`locdz`) — Danh sách chuyến, Xe & Tác nghiệp | **PASS** | Khớp `/me/driver-trips`, `/me/driver-vehicle` 1-API |
