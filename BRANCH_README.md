# Nhánh `feat/s1-database-schema` (PR #3 — Sprint 1 / WBS `1.2.1`)

**Mục tiêu nhánh:** Thiết kế CSDL 4NF (Flyway V1, V2, V3, V5) & tài liệu ERD

---

## 1. Những gì đã làm trên nhánh này

| Commit | Tác giả | Nội dung công việc |
|---|---|---|
| `a538d70` | **Mạnh Hà Huy** | feat(db): add V1 migration for auth module (users, sessions, blacklist) |
| `8335099` | **Mạnh Hà Huy** | feat(db): add V2 migration for bus companies, members & RBAC roles |
| `c243809` | **Lê Quang Lộc** | feat(db): add V3 migration for areas & routes |
| `16ff987` | **Lê Quang Lộc** | feat(db): add V5 migration for trips, assignments & history events |
| `941b2fd` | **Mạnh Hà Huy** | docs(db): add 4NF Database ERD documentation (Mermaid erDiagram) |

### Các file chính được thêm / cập nhật

- `docs/DATABASE.md`
- `src/main/resources/db/migration/V1__init_auth_module.sql`
- `src/main/resources/db/migration/V2__init_company_hr_module.sql`
- `src/main/resources/db/migration/V3__init_area_route_module.sql`
- `src/main/resources/db/migration/V5__init_trip_operation_module.sql`

---

## 2. Thành viên đóng góp & Phần việc đảm nhận

| Thành viên | Email Git | Phần việc đã thực hiện |
|---|---|---|
| **Mạnh Hà Huy** | `manhhahuyqnh@gmail.com` | `a538d70`: feat(db): add V1 migration for auth module (users, sessions, blacklist)<br>`8335099`: feat(db): add V2 migration for bus companies, members & RBAC roles<br>`941b2fd`: docs(db): add 4NF Database ERD documentation (Mermaid erDiagram) |
| **Lê Quang Lộc** | `lequangloc2006.hl@gmail.com` | `c243809`: feat(db): add V3 migration for areas & routes<br>`16ff987`: feat(db): add V5 migration for trips, assignments & history events |
