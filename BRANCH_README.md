# Nhánh `feat/s1-auth-rbac` (PR #4 — Sprint 1 / WBS `1.3.1`)

**Mục tiêu nhánh:** Xác thực JWT, phân quyền RBAC theo nhà xe & API tài khoản/hồ sơ

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `1cab531` | **Vũ Hoàng Dương** | feat(auth): add UserAccount, AuthSession, BlacklistToken & Company RBAC entities/repos |
| `598fc36` | **Vũ Hoàng Dương** | feat(security): implement JwtService, JwtAuthenticationFilter, SecurityConfig & CompanyAuthorization |
| `a495fcd` | **Phạm Quốc Anh** | feat(auth): implement register, login, refresh token & logout blacklist APIs |
| `2cc449d` | **Phạm Quốc Anh** | feat(profile): implement /me profile, update profile & my-companies APIs |

### Các file chính được thêm / cập nhật

- `src/main/java/com/example/vivuviet/config/SecurityConfig.java`
- `src/main/java/com/example/vivuviet/controller/auth/AuthController.java`
- `src/main/java/com/example/vivuviet/controller/auth/MeController.java`
- `src/main/java/com/example/vivuviet/dto/request/auth/LoginRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/auth/RefreshRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/auth/RegisterRequest.java`
- `src/main/java/com/example/vivuviet/dto/request/auth/UpdateProfileRequest.java`
- `src/main/java/com/example/vivuviet/dto/response/auth/MeResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/auth/MyCompanyResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/auth/ProfileResponse.java`
- `src/main/java/com/example/vivuviet/dto/response/auth/TokenResponse.java`
- `src/main/java/com/example/vivuviet/entity/auth/AuthSession.java`
- `src/main/java/com/example/vivuviet/entity/auth/BlacklistToken.java`
- `src/main/java/com/example/vivuviet/entity/auth/UserAccount.java`
- `src/main/java/com/example/vivuviet/entity/company/BusCompany.java`
- `src/main/java/com/example/vivuviet/entity/company/CompanyMember.java`
- `src/main/java/com/example/vivuviet/entity/company/CompanyMemberRole.java`
- `src/main/java/com/example/vivuviet/repository/auth/AuthSessionRepository.java`
- `src/main/java/com/example/vivuviet/repository/auth/BlacklistTokenRepository.java`
- `src/main/java/com/example/vivuviet/repository/auth/UserRepository.java`
- `src/main/java/com/example/vivuviet/repository/company/BusCompanyRepository.java`
- `src/main/java/com/example/vivuviet/repository/company/CompanyMemberRepository.java`
- `src/main/java/com/example/vivuviet/repository/company/CompanyMemberRoleRepository.java`
- `src/main/java/com/example/vivuviet/security/CompanyAuthorization.java`
- `src/main/java/com/example/vivuviet/security/JwtAuthenticationFilter.java`
- `src/main/java/com/example/vivuviet/security/JwtService.java`
- `src/main/java/com/example/vivuviet/service/auth/AuthService.java`
- `src/main/java/com/example/vivuviet/service/auth/ProfileService.java`
- `src/main/java/com/example/vivuviet/service/auth/impl/AuthServiceImpl.java`
- `src/main/java/com/example/vivuviet/service/auth/impl/BlacklistCleanupService.java`
- `src/main/java/com/example/vivuviet/service/auth/impl/ProfileServiceImpl.java`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Vũ Hoàng Dương** | `vuhoangduong3005@gmail.com` | `1cab531`: feat(auth): add UserAccount, AuthSession, BlacklistToken & Company RBAC entities/repos<br>`598fc36`: feat(security): implement JwtService, JwtAuthenticationFilter, SecurityConfig & CompanyAuthorization |
| **Phạm Quốc Anh** | `phamquocanh149hl@gmail.com` | `a495fcd`: feat(auth): implement register, login, refresh token & logout blacklist APIs<br>`2cc449d`: feat(profile): implement /me profile, update profile & my-companies APIs |
