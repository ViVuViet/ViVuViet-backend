# Nhánh `test/s1-auth-security` (PR #5 — Sprint 1 / WBS `1.3.3`)

**Mục tiêu nhánh:** Cấu hình test profile, Test Plan, Unit Tests & Integration Tests Auth/RBAC

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `6b6fdce` | **Lê Quang Lộc** | test(setup): configure test profile, test plan & Spring context smoke test |
| `3b01133` | **Lê Quang Lộc** | test(unit): add JwtServiceTest & NormalizationUtilsTest |
| `0e53dd9` | **Mạnh Hà Huy** | test(unit): add GlobalExceptionHandlerTest |
| `9f7d11f` | **Mạnh Hà Huy** | test(auth): add integration tests for auth, refresh, blacklist & RBAC |

### Các file chính được thêm / cập nhật

- `src/test/java/com/example/vivuviet/ViVuVietApplicationTests.java`
- `src/test/java/com/example/vivuviet/unit/GlobalExceptionHandlerTest.java`
- `src/test/java/com/example/vivuviet/unit/JwtServiceTest.java`
- `src/test/java/com/example/vivuviet/unit/NormalizationUtilsTest.java`
- `src/test/resources/application-test.properties`
- `tests/README.md`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Lê Quang Lộc** | `lequangloc2006.hl@gmail.com` | `6b6fdce`: test(setup): configure test profile, test plan & Spring context smoke test<br>`3b01133`: test(unit): add JwtServiceTest & NormalizationUtilsTest |
| **Mạnh Hà Huy** | `manhhahuyqnh@gmail.com` | `0e53dd9`: test(unit): add GlobalExceptionHandlerTest<br>`9f7d11f`: test(auth): add integration tests for auth, refresh, blacklist & RBAC |
