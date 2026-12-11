# Nhánh `chore/s1-project-setup` (PR #1 — Sprint 1 / WBS `1.1.1`)

**Mục tiêu nhánh:** Khởi tạo dự án Spring Boot 4, Docker PostgreSQL 16 & lõi dùng chung

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `3bb9cea` | **Đỗ Lê Hoàng** | chore(setup): init Spring Boot 4 project, pom.xml & Maven wrapper |
| `e9bffdf` | **Đỗ Lê Hoàng** | chore(docker): add PostgreSQL 16 compose.yaml & app properties |
| `7c4bdc2` | **Đỗ Lê Hoàng** | feat(core): add BaseEntity, BaseResponse, PageResponse, Enums & GlobalExceptionHandler |

### Các file chính được thêm / cập nhật

- `.env.example`
- `.gitattributes`
- `.gitignore`
- `.mvn/wrapper/.gitkeep`
- `.mvn/wrapper/maven-wrapper.properties`
- `compose.yaml`
- `docker/.gitkeep`
- `mvnw`
- `mvnw.cmd`
- `pom.xml`
- `src/main/java/com/example/vivuviet/ViVuVietApplication.java`
- `src/main/java/com/example/vivuviet/dto/request/BaseRequest.java`
- `src/main/java/com/example/vivuviet/dto/response/BaseResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/PageResponse.java`
- `src/main/java/com/example/vivuviet/entity/common/BaseEntity.java`
- `src/main/java/com/example/vivuviet/exception/ApplicationCode.java`
- `src/main/java/com/example/vivuviet/exception/ApplicationException.java`
- `src/main/java/com/example/vivuviet/exception/GlobalExceptionHandler.java`
- `src/main/java/com/example/vivuviet/util/Enums.java`
- `src/main/java/com/example/vivuviet/util/NormalizationUtils.java`
- `src/main/resources/.gitkeep`
- `src/main/resources/application-docker.properties`
- `src/main/resources/application.properties`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Đỗ Lê Hoàng** | `dolehoag6a.td@gmail.com` | `3bb9cea`: chore(setup): init Spring Boot 4 project, pom.xml & Maven wrapper<br>`e9bffdf`: chore(docker): add PostgreSQL 16 compose.yaml & app properties<br>`7c4bdc2`: feat(core): add BaseEntity, BaseResponse, PageResponse, Enums & GlobalExceptionHandler |
