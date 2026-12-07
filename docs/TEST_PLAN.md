# KẾ HOẠCH KIỂM THỬ POLYBUILDING (TEST PLAN)

* **Dự án:** Hệ thống quản lý chung cư Polybuilding
* **Sinh viên:** Nguyễn Vũ Hoài Thương - TV00417
* **Nền tảng:** Java 25, Maven, Jakarta Servlet/JSP, Hibernate, SQL Server.
* **Môi trường kiểm thử:** JUnit 5 cho unit tests; Tomcat nhúng, Selenium, TestNG và Chrome headless cho UI smoke tests.

---

## 1. MỤC TIÊU KIỂM THỬ
* Đưa ứng dụng đang nằm tại `src/` vào Maven reactor để production code và test code thực sự được compile.
* Kiểm thử servlet đăng nhập thật với DAO mock cho các nhánh tài khoản không tồn tại/bị khóa, mật khẩu sai, sai vai trò, cư dân chưa gán căn hộ và đăng nhập cư dân thành công; kiểm tra ánh xạ trang theo vai trò, BCrypt và parser sao kê.
* Kiểm thử giao diện đăng nhập thật bằng Selenium: tải trang JSP, kiểm tra xác thực form theo nhiều bộ dữ liệu, sáu vai trò và nút hiện/ẩn mật khẩu.
* Xây dựng Page Object cho đăng nhập, màn hình Ban quản lý cấp tài khoản và các thao tác CRUD/trạng thái tài khoản.
* Chạy unit tests và UI smoke suite tự động trong GitHub Actions; lưu báo cáo và ảnh khi test lỗi.

## 2. PHẠM VI KIỂM THỬ
* **In-Scope:** Compile toàn bộ mã Java ứng dụng; kiểm tra validation đăng nhập, điều hướng theo vai trò, BCrypt, parser sao kê; giao diện đăng nhập chạy trên Tomcat và Chrome.
* **Ngoài phạm vi:** Hiệu năng, kiểm thử xâm nhập, tích hợp thực với SQL Server và thao tác CRUD bằng dữ liệu đã seed. Đăng nhập thành công trong JUnit dùng DAO mock, không chứng minh kết nối DB hay dữ liệu production.
* **Điều kiện UI:** `mvn clean verify` đóng gói WAR, khởi chạy Tomcat nhúng và mở Chrome headless. Bộ smoke UI chỉ gọi validation trước truy vấn DB; Page Object cho cấp/quản lý tài khoản yêu cầu phiên Ban quản lý và chưa chạy trong CI không có SQL fixture.

## 3. TIÊU CHÍ HOÀN THÀNH
* `mvn clean test-compile` biên dịch production code và test code của ứng dụng.
* `mvn clean test` chạy toàn bộ JUnit tests; `mvn clean verify` chạy thêm TestNG/Selenium smoke suite.
* Mọi test chạy đều pass; report Surefire/Failsafe được tạo.
* Workflow GitHub Actions hoàn tất xanh và tải artifact báo cáo/ảnh lên. Trạng thái GitHub chỉ xác nhận sau khi workflow chạy trên remote.

## 4. KẾT QUẢ CHẠY GẦN NHẤT
* Lần chạy unit gần nhất sau khi thay test giả bằng test servlet thật: `mvn --batch-mode -pl application -am test`; 19 test pass, 0 failure/error/skipped.
* UI suite đã mở rộng từ 9 lên 12 ca. Lần kiểm tra gần nhất (`mvn --batch-mode verify`, 06/12/2026) đạt 19/19 JUnit; Tomcat nhúng khởi chạy được WAR và readiness request tới `/dang-nhap` trả HTTP 200. Các tương tác Selenium chưa chạy vì Windows Application Control chặn `selenium-manager.exe` khi khởi tạo ChromeDriver. Đây là giới hạn môi trường chạy, chưa phải bằng chứng UI suite pass hay lỗi chức năng của ứng dụng.
* Báo cáo: `application/target/surefire-reports/` và `ui-tests/target/failsafe-reports/`.
* Lần full verify trước đó đạt 19 unit và 9 UI tests khi truyền đường dẫn ChromeDriver tương thích qua system property. Để xác minh 12 ca hiện tại, chạy lại trên môi trường cho phép ChromeDriver hoặc truyền đường dẫn tới driver được cấp phép.
* GitHub Actions run `46829738990` đã xanh trên commit trước các thay đổi checklist hiện tại. Cần push các thay đổi và kiểm tra run mới để xác nhận trạng thái hiện tại.
