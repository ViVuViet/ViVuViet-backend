# Nhánh `test/s2-booking-concurrency` (PR #11 — Sprint 2 / WBS `2.1.4`)

**Mục tiêu nhánh:** Unit Tests 7 bộ lọc, Integration Tests đặt/hủy vé & chống double-booking đa luồng

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `f4eacd8` | **Lê Quang Lộc** | test(unit): add BookingViewFilterRegistryTest covering all 7 view strategies |
| `094059b` | **Lê Quang Lộc** | test(booking): add booking creation, seat lock & cancellation integration tests |
| `af6bb4b` | **Mạnh Hà Huy** | test(booking): add 2-thread concurrent double-booking prevention test |
| `be53001` | **Mạnh Hà Huy** | docs(test): add functional & E2E test case specifications |

### Các file chính được thêm / cập nhật

- `src/test/java/com/example/vivuviet/unit/BookingViewFilterRegistryTest.java`
- `tests/cases/functional-and-e2e.md`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Lê Quang Lộc** | `lequangloc2006.hl@gmail.com` | `f4eacd8`: test(unit): add BookingViewFilterRegistryTest covering all 7 view strategies<br>`094059b`: test(booking): add booking creation, seat lock & cancellation integration tests |
| **Mạnh Hà Huy** | `manhhahuyqnh@gmail.com` | `af6bb4b`: test(booking): add 2-thread concurrent double-booking prevention test<br>`be53001`: docs(test): add functional & E2E test case specifications |
