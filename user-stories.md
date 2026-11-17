# Tài liệu Use Case & User Stories Dự án CNPM — Vi Vu Việt (Full-stack)

> **Dự án:** VI VU VIỆT — Web MVP Quản lý Đặt vé và Điều hành Xe ghép  
> **Project Manager:** Đỗ Lê Hoàng · **Thời gian:** `2026-10-27` → `2026-12-15` (3 Sprints)  
> **Nguồn đối chiếu:** Kế hoạch Agile (`vivuvit.xlsx`), Backend Spring Boot (`ViVuViet-backend`, hiện đang ở mốc **Sprint 1** trên `main`) & 3 ứng dụng Frontend (`ViVuViet-frontend-user`, `ViVuViet-frontend-admin`, `ViVuViet-frontend-driver`).

---

## 1. Bảng tổng hợp Use Case / Feature theo Kế hoạch & Tiến độ

| WBS | Use Case / Feature | Tác nhân | Story Points | Thời gian | Thành viên phụ trách (DB / BE / FE) | Trạng thái (`vivuvit.xlsx` & Repo) |
| :---: | :--- | :--- | :---: | :---: | :--- | :---: |
| **1.1** | Thiết lập hệ thống & UI/UX tổng thể | Cả 3 tác nhân | 5 | 27/10 – 28/10 | Đỗ Lê Hoàng, Hà Đức Duy, Nguyễn Thái Bình | ✅ Complete |
| **1.2** | Thiết kế CSDL Tổng thể (ERD) | Hệ thống | 5 | 28/10 – 29/10 | Mạnh Hà Huy, Lê Quang Lộc | ✅ Complete (`DATABASE_DESIGN.md`) |
| **1.3** | **UC01:** Xác thực & Phân quyền (RBAC) | Khách hàng, Tài xế, Admin/Điều hành | 10 | 30/10 – 02/11 | Vũ Hoàng Dương, Phạm Quốc Anh, Hà Đức Duy, Nguyễn Thái Bình | ✅ Complete (BE + FE) |
| **1.4** | **UC02:** Quản lý Tuyến đường & Chuyến xe | Admin/Điều hành, Khách hàng | 10 | 03/11 – 06/11 | Vũ Hoàng Dương, Phạm Quốc Anh, Hà Đức Duy, Nguyễn Thái Bình | ✅ Complete (BE + FE) |
| **1.5** | Tích hợp & Demo Sprint 1 | Cả 3 tác nhân | 8 | 07/11 – 09/11 | Lại Quốc Minh, Đỗ Lê Hoàng | ✅ Complete (`ba6d0b9`) |
| **2.1** | **UC03:** Đặt vé, Quản lý chỗ ngồi & Hủy vé | Khách hàng, Admin/Điều hành | 15 | 10/11 – 15/11 | Mạnh Hà Huy, Lê Quang Lộc, Vũ Hoàng Dương, Phạm Quốc Anh, Hà Đức Duy, Nguyễn Thái Bình | ✅ Complete (FE đã xong; BE chờ merge nhánh Sprint 2) |
| **2.3** | Tích hợp & Demo Sprint 2 | Cả 3 tác nhân | 10 | 21/11 – 23/11 | Lại Quốc Minh, Đỗ Lê Hoàng | ⏳ Not Started |
| **3.2** | **UC04:** Hệ thống Thông báo trạng thái chuyến đi | Khách hàng, Tài xế, Admin/Điều hành | 8 | 30/11 – 03/12 | Vũ Hoàng Dương, Phạm Quốc Anh, Hà Đức Duy, Nguyễn Thái Bình | ⏳ Not Started |
| **3.3** | **UC05:** Admin Dashboard, Thống kê & Tài khoản | Admin/Điều hành | 12 | 04/12 – 09/12 | Mạnh Hà Huy, Lại Quốc Minh, Đỗ Lê Hoàng, Hà Đức Duy, Nguyễn Thái Bình | ⏳ Not Started |
| **3.4** | Kiểm thử tổng thể (UAT) & Đóng gói | Cả 3 tác nhân | 8 | 10/12 – 15/12 | Cả nhóm | ⏳ Not Started |

---

## 2. Chi tiết Use Case & User Stories (Full-stack: DB – Backend – Frontend)

### SPRINT 1: Nền tảng & Quản lý danh mục (`27/10 – 09/11/2026` — 38 SP — ✅ Complete)

#### Nền tảng: Thiết lập hệ thống & Thiết kế CSDL (`1.1`, `1.2`, `1.5` — ✅ Complete)
- **`US-00.1` (Setup & UI Khung):** Là thành viên dự án (**Đỗ Lê Hoàng, Hà Đức Duy, Nguyễn Thái Bình**), tôi muốn khởi tạo backend Spring Boot (`pom.xml`, `compose.yaml`, PostgreSQL, Swagger) và 3 repo frontend (`user`, `admin`, `driver`), để cả nhóm có nền tảng phát triển đồng bộ.
- **`US-00.2` (Database ERD):** Là kỹ sư CSDL (**Mạnh Hà Huy, Lê Quang Lộc**), tôi muốn phân tích và thiết kế ERD tổng thể (`DATABASE_DESIGN.md` — `UserAccount`, `AuthSession`, `BusCompany`, `CompanyMember`, `Area`, `Route`, `Trip`), để làm chuẩn dữ liệu cho Backend và Frontend.
- **`US-00.3` (Tích hợp & Seed Demo Sprint 1):** Là người phụ trách tích hợp (**Lại Quốc Minh, Đỗ Lê Hoàng**), tôi muốn tạo dữ liệu demo (`SprintOneDemoSeeder.java`: hãng ViVuViet Demo, tài khoản `admin@vivuviet.demo`, khu vực Hà Nội – Đà Nẵng) và tích hợp API Sprint 1 vào Frontend.

---

#### `UC01`: Xác thực & Phân quyền (`Feature 3 / 1.3` — 10 SP — ✅ Complete)
**Phụ trách:** Vũ Hoàng Dương, Phạm Quốc Anh *(Backend)* · Hà Đức Duy, Nguyễn Thái Bình *(Frontend)*

##### `US-01.1` — API Đăng ký, Đăng nhập & Phân quyền RBAC (Backend)
- **Với vai trò là** Người dùng hệ thống (Khách hàng, Tài xế, Admin/Điều hành), **tôi muốn** đăng ký/đăng nhập qua JWT API và được kiểm tra quyền theo hãng/vai trò (`CompanyAuthorization`), **để** bảo vệ các endpoint nghiệp vụ.
- **Acceptance Criteria:**
  - [x] API trong `AuthController.java`: `/api/v1/auth/register`, `/login`, `/refresh`, `/logout`, `/me` và `MeController.java` (`/api/v1/me/companies`).
  - [x] Bảo mật JWT + Blacklist token (`JwtService.java`, `JwtAuthenticationFilter.java`, `SecurityConfig.java`).
  - [x] Kiểm thử luồng xác thực tại `AuthFlowTests.java`.

##### `US-01.2` — Giao diện Đăng nhập/Đăng ký & Bảo vệ Route theo Vai trò (Frontend)
- **Với vai trò là** Khách hàng / Admin / Tài xế, **tôi muốn** đăng nhập trên giao diện riêng của từng cổng và tự động bị chặn nếu sai quyền, **để** sử dụng hệ thống an toàn.
- **Acceptance Criteria:**
  - [x] Customer Web (`ViVuViet-frontend-user`): `dang-nhap/`, `dang-ky/`, `ho-so/`, `src/api/auth/*`.
  - [x] Admin Portal (`ViVuViet-frontend-admin`): `(auth)/`, `session-gate.tsx`, `access-denied.tsx`, `use-admin-access.ts`.
  - [x] Driver App (`ViVuViet-frontend-driver`): `(driver)/dang-nhap/`.

---

#### `UC02`: Quản lý Tuyến đường & Chuyến xe (`Feature 4 / 1.4` — 10 SP — ✅ Complete)
**Phụ trách:** Vũ Hoàng Dương, Phạm Quốc Anh *(Backend)* · Hà Đức Duy, Nguyễn Thái Bình *(Frontend)*

##### `US-02.1` — API CRUD Tuyến đường, Khu vực & Chuyến xe (Backend)
- **Với vai trò là** Admin/Điều hành và Khách hàng, **tôi muốn** hệ thống cung cấp API quản lý khu vực, tuyến đường, tạo/publish chuyến xe và tìm kiếm chuyến công khai, **để** vận hành lịch trình và phục vụ khách tra cứu.
- **Acceptance Criteria:**
  - [x] `AreaController.java` (`GET /api/v1/areas`).
  - [x] `RouteController.java` (`POST/GET/PUT/DELETE /api/v1/bus-companies/{company_id}/routes`).
  - [x] `TripManagementController.java` (`POST/GET/PUT /api/v1/bus-companies/{company_id}/trips`, `POST .../publish`).
  - [x] `PublicTripController.java` (`GET /api/v1/trips` lọc theo khu vực đi/đến và ngày khởi hành).

##### `US-02.2` — Giao diện Quản lý Tuyến/Chuyến (Admin) & Tìm kiếm Chuyến (User)
- **Với vai trò là** Admin/Điều hành và Khách hàng, **tôi muốn** thao tác quản lý tuyến đường, chuyến xe trên Admin Portal và tìm kiếm, lọc chuyến trên Customer Web, **để** vận hành và đặt vé thuận tiện.
- **Acceptance Criteria:**
  - [x] Admin Portal: `tuyen-duong/` (board, form modal, confirm modal), `chuyen/` (board, table, lịch, form modal), `src/api/tuyen-duong/*`, `src/api/chuyen/*`.
  - [x] Customer Web: `(home)/` (`booking-form.tsx`, `area-field.tsx`), `ket-qua-tim-chuyen/` (`search-results.tsx`, `ride-card.tsx`, `results-filter-bar.tsx`), `src/api/area/*`, `src/api/trip/*`.

---

### SPRINT 2: Nghiệp vụ Đặt vé & Điều hành (`10/11 – 23/11/2026` — 🟡 In Progress)

#### `UC03`: Đặt vé, Quản lý chỗ ngồi & Hủy vé (`Feature 6 / 2.1` — 15 SP — ✅ Complete)
**Phụ trách:** Mạnh Hà Huy, Lê Quang Lộc *(DB/Analysis)* · Vũ Hoàng Dương, Phạm Quốc Anh *(Backend)* · Hà Đức Duy, Nguyễn Thái Bình *(Frontend)*

##### `US-03.1` — Thiết kế bảng Vé & API Tạo/Hủy vé, Kiểm tra sức chứa (DB & Backend)
- **Với vai trò là** Hệ thống / Khách hàng, **tôi muốn** backend áp dụng đúng quy tắc đặt/hủy vé (`HOLDING`, `CONFIRMED`, `CANCELLED`, `EXPIRED`) và kiểm tra sức chứa ghế trống trước khi ghi nhận vé, **để** không xảy ra trùng ghế hoặc quá tải xe.
- **Acceptance Criteria:**
  - [x] Phân tích quy tắc đặt/hủy vé và thiết kế bảng Vé (`2.1.1`).
  - [x] API tạo đơn giữ chỗ, xác nhận vé, hủy vé và kiểm tra sức chứa (`2.1.2` — *Frontend đã tích hợp `src/api/booking/*` và `src/api/don-dat/*`; Backend cần merge code Sprint 2 lên `main`*).
  - [x] Kiểm thử luồng đặt vé (`2.1.4`).

##### `US-03.2` — UI Chọn chuyến, Chọn ghế, Đặt vé & Lịch sử vé (Frontend)
- **Với vai trò là** Khách hàng, **tôi muốn** chọn vị trí ghế trên sơ đồ xe, nhập điểm đón/trả để đặt vé và theo dõi/hủy vé trong lịch sử chuyến, **để** chủ động quản lý hành trình của mình.
- **Acceptance Criteria:**
  - [x] Customer Web: `chi-tiet-chuyen/` (`seat-map.tsx`, `booking-panel.tsx`), `dat-cho-thanh-cong/` (`ticket-card.tsx`, `ticket-qr.tsx`), `chuyen-cua-toi/` (`trip-tabs.tsx`, `cancel-modal.tsx`), `src/api/booking/*`.
  - [x] Admin Portal: `don-dat/` (`don-dat-board.tsx`, `don-dat-detail-drawer.tsx`, `don-dat-cancel-modal.tsx`), `src/api/don-dat/*`.

---

### SPRINT 3: Tính năng nâng cao & Quản trị (`24/11 – 15/12/2026` — ⏳ Not Started)

#### `UC04`: Hệ thống Thông báo trạng thái chuyến đi (`Feature 10 / 3.2` — 8 SP — ⏳ Not Started)
**Phụ trách:** Vũ Hoàng Dương, Phạm Quốc Anh *(Backend)* · Hà Đức Duy, Nguyễn Thái Bình *(Frontend)*

- **User Story (`US-04.1`):**  
  Với vai trò là **Khách hàng / Tài xế / Admin (Điều hành)**, tôi muốn nhận thông báo kịp thời khi trạng thái chuyến đi hoặc đơn đặt vé thay đổi (đã ghép chuyến, sắp đón, bắt đầu di chuyển, hủy/sự cố), để chủ động nắm bắt lịch trình.
- **Acceptance Criteria:**
  - [ ] `3.2.1` Viết API thông báo trạng thái chuyến đi *(Backend)*.
  - [ ] `3.2.2` Làm UI hiển thị thông báo trên ứng dụng *(Frontend)*.

---

#### `UC05`: Admin Dashboard, Thống kê & Tài khoản (`Feature 11 / 3.3` — 12 SP — ⏳ Not Started)
**Phụ trách:** Mạnh Hà Huy, Lại Quốc Minh, Đỗ Lê Hoàng *(Backend)* · Hà Đức Duy, Nguyễn Thái Bình *(Frontend)*

- **User Story (`US-05.1`):**  
  Với vai trò là **Admin (Điều hành)**, tôi muốn xem Dashboard tổng quan, thống kê doanh thu, số lượng chuyến xe và quản lý tài khoản người dùng/nhân viên, để theo dõi hiệu quả vận hành của toàn hệ thống.
- **Acceptance Criteria:**
  - [ ] `3.3.1` Viết API thống kê doanh thu, chuyến xe, tài khoản *(Backend)*.
  - [ ] `3.3.2` Làm UI Dashboard và Quản lý tài khoản Admin *(Frontend — hoàn thiện các module `tong-quan/`, `doanh-thu/`, `khach-hang/` hiện đang là `.gitkeep` trong `ViVuViet-frontend-admin`)*.
  - [ ] `3.3.3` Test tính năng Admin *(Testing)*.

---

#### Đóng gói & UAT (`Feature 12 / 3.4` — 8 SP — ⏳ Not Started)
- **`US-06.1` (UAT & Đóng gói):** Cả nhóm thực hiện kiểm thử tổng thể toàn hệ thống (UAT) từ `10/12 – 15/12/2026` và đóng gói bàn giao Web MVP.
