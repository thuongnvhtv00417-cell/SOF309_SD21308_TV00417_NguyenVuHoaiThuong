# Nhật ký AI: Phân tích và xử lý lỗi kiểm thử

## 1. Bối cảnh
- Chạy `mvn --batch-mode clean verify` trên Windows, Java 25, Chrome 158.
- Unit suite chạy thành công; UI suite dùng TestNG, Selenium và Tomcat nhúng.

## 2. Lỗi ban đầu
- Failsafe báo `NoSuchDriverException` khi Selenium Manager không lấy được ChromeDriver.
- Log ghi nhận timeout khi đọc danh sách Chrome for Testing và kết nối tới `storage.googleapis.com` bị reset.
- Lần chạy đầu có 2 UI test lỗi, 4 test bị bỏ qua do không khởi tạo được WebDriver.
- Tomcat cũng ghi `Unable to create the directory ...\webapps\ROOT` vì thư mục appBase chưa được tạo trước khi start.

## 3. Nguyên nhân và thay đổi
- Nguyên nhân Selenium: môi trường local không tải ổn định ChromeDriver từ máy chủ Google; không phải lỗi locator hay chức năng trang.
- Tải ChromeDriver 158.0.8127.91 từ Chrome for Testing chính thức, tương thích với Chrome 158.0.8127.88, và truyền đường dẫn bằng `-Dwebdriver.chrome.driver`.
- Cập nhật `EmbeddedTomcatTestServer` để tạo thư mục `webapps` và đặt rõ Tomcat appBase trước khi khởi động.

## 4. Xác minh sau xử lý
- Lệnh: `mvn --batch-mode clean verify -Dwebdriver.chrome.driver=<đường-dẫn-chromedriver.exe>`.
- Kết quả: BUILD SUCCESS; JUnit 19/19 pass; TestNG/Selenium 9/9 pass; không có test lỗi hoặc bị bỏ qua.
- Failsafe report: `ui-tests/target/failsafe-reports/testng-results.xml`.
- Không có ảnh lỗi được tạo trong lần chạy thành công.

## 5. Giới hạn còn lại
- GitHub Actions chưa chạy trên remote nên chưa thể khẳng định workflow hoặc artifact đã xanh/tải được.
- Đăng nhập thành công, CRUD và kiểm thử dữ liệu SQL Server chưa thuộc smoke suite; cần cấu hình SQL Server và dữ liệu test riêng.
