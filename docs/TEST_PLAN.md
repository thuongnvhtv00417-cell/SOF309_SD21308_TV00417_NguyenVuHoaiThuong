# KẾ HOẠCH KIỂM THỬ POLYBUILDING (TEST PLAN)

* **Dự án:** Hệ thống quản lý chung cư Polybuilding
* **Sinh viên:** Nguyễn Vũ Hoài Thương - TV00417
* **Nền tảng:** Java 25, Maven, Jakarta Servlet/JSP, Hibernate, SQL Server.
* **Môi trường kiểm thử:** JUnit 5 cho unit tests; Tomcat nhúng, Selenium, TestNG và Chrome headless cho UI smoke tests.

---

## 1. MỤC TIÊU KIỂM THỬ
* Đưa ứng dụng đang nằm tại `src/` vào Maven reactor để production code và test code thực sự được compile.
* Kiểm thử các nhánh đăng nhập không cần database, ánh xạ trang theo vai trò, mã hóa mật khẩu và phân tích sao kê.
* Kiểm thử giao diện đăng nhập thật bằng Selenium: tải trang JSP, kiểm tra xác thực form, sáu vai trò và nút hiện/ẩn mật khẩu.
* Chạy unit tests và UI smoke suite tự động trong GitHub Actions; lưu báo cáo và ảnh khi test lỗi.

## 2. PHẠM VI KIỂM THỬ
* **In-Scope:** Compile toàn bộ mã Java ứng dụng; kiểm tra validation đăng nhập, điều hướng theo vai trò, BCrypt, parser sao kê; giao diện đăng nhập chạy trên Tomcat và Chrome.
* **Ngoài phạm vi:** Hiệu năng, kiểm thử xâm nhập, đăng nhập thành công/CRUD cần dữ liệu SQL Server đã seed. Các kiểm thử DB này không được báo là pass bởi smoke suite hiện tại.
* **Điều kiện UI:** `mvn clean verify` đóng gói WAR, khởi chạy Tomcat nhúng và mở Chrome headless. Các luồng Selenium hiện không gửi thông tin tài khoản thật.

## 3. TIÊU CHÍ HOÀN THÀNH
* `mvn clean test-compile` biên dịch production code và test code của ứng dụng.
* `mvn clean test` chạy toàn bộ JUnit tests; `mvn clean verify` chạy thêm TestNG/Selenium smoke suite.
* Mọi test chạy đều pass; report Surefire/Failsafe được tạo.
* Workflow GitHub Actions hoàn tất xanh và tải artifact báo cáo/ảnh lên. Trạng thái GitHub chỉ xác nhận sau khi workflow chạy trên remote.

## 4. KẾT QUẢ CHẠY GẦN NHẤT
* Lệnh: `mvn --batch-mode clean verify -Dwebdriver.chrome.driver=<đường-dẫn-chromedriver.exe>` trên Java 25.
* Kết quả: 19 unit tests và 9 UI smoke tests pass; 0 failure, 0 error, 0 skipped.
* Báo cáo: `application/target/surefire-reports/` và `ui-tests/target/failsafe-reports/`.
* Mạng local chặn Selenium Manager tải ChromeDriver tự động, nên lần chạy này truyền đường dẫn ChromeDriver tương thích qua system property. README có hướng dẫn thay đường dẫn theo máy.
* GitHub Actions chưa chạy trên remote; cần push code trước khi xác nhận trạng thái workflow và tải artifact.
