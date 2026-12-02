# ĐẶC TẢ NGHIỆP VỤ POLYBUILDING (SPECIFICATIONS)
> Hệ thống quản lý chung cư với giao diện JSP và backend Jakarta Servlet.

---

## 1. THÔNG TIN DỰ ÁN
* **Tên đề tài:** Hệ thống quản lý chung cư Polybuilding
* **Công nghệ:** Java 25, Maven, Jakarta Servlet/JSP, Jakarta Persistence (Hibernate), SQL Server, Tomcat 11.
* **Kiểm thử:** JUnit 5, TestNG, Selenium WebDriver, Chrome headless.
* **URL chạy local:** `http://localhost:8080`

## 2. QUY TẮC NGHIỆP VỤ (BUSINESS RULES)
* **Đăng nhập:** Tên đăng nhập và mật khẩu bắt buộc. Mật khẩu được xác thực bằng BCrypt; tài khoản bị khóa không được đăng nhập.
* **Phân quyền:** Có sáu lựa chọn: Cư dân (`CD`), Ban quản lý (`BQL`), Lễ tân, Kỹ thuật, Kế toán và Bảo vệ (`NV` theo bộ phận). Vai trò chọn trên giao diện phải khớp với vai trò/bộ phận của tài khoản.
* **Điều kiện hồ sơ:** Cư dân phải được gán căn hộ; nhân viên thường phải có hồ sơ nhân viên trước khi vào hệ thống.
* **Điều hướng sau đăng nhập:** Cư dân → `/cudan/thong-bao`; Ban quản lý → `/banquanly/binh-chon`; các bộ phận nhân viên → màn hình nghiệp vụ tương ứng.
* **Quyền truy cập:** Người chưa đăng nhập được chuyển tới trang đăng nhập; truy cập sai khu vực vai trò hiển thị trang 403.
* **Nghiệp vụ chính:** Cư dân xem hóa đơn, gửi phản ánh và đặt tiện ích; Lễ tân quản lý cư dân/thẻ/sự cố; Kỹ thuật xử lý công việc; Kế toán quản lý chỉ số/hóa đơn/đối soát; Bảo vệ ghi ca trực/tuần tra; Ban quản lý quản trị tài khoản và hoạt động tòa nhà.

## 3. NGOÀI PHẠM VI
* Đăng ký tài khoản tự phục vụ không có trong giao diện hiện tại; tài khoản do Ban quản lý cấp.
* Các luồng cần cơ sở dữ liệu SQL Server thật (đăng nhập thành công và CRUD dữ liệu) không được giả định là đã kiểm thử bằng bộ smoke test.
