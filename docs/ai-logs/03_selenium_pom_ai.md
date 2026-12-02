# Nhật ký AI: Selenium Page Object và UI smoke tests

## 1. Ngữ cảnh và mục tiêu
- Trang đăng nhập thật nằm trong `src/main/webapp/WEB-INF/views/dang-nhap.jsp`.
- Page Object cũ dùng locator `error-message` không tồn tại và test đăng nhập bị `@Disabled`.

## 2. Prompt đã gửi
> "giúp t làm tuần 1-5 để t nộp cho thầy chạy cho thầy coi"

## 3. Kết quả hỗ trợ
- Page Object dùng locator của JSP thật: `username`, `password`, `btnSubmitLogin`, `errorBanner` và các tab vai trò.
- Tạo TestNG/Selenium suite chạy Chrome headless, kiểm tra trang đăng nhập, validation form trống, sáu vai trò và hiện/ẩn mật khẩu.
- Tomcat nhúng triển khai WAR của ứng dụng trong suốt UI suite; không dùng tài khoản giả hoặc cần kết nối DB cho smoke tests.
- Listener lưu ảnh lỗi trong `ui-tests/target/screenshots/`.

## 4. Giới hạn và xác minh
- Test đăng nhập thành công, phân quyền qua DB và các CRUD thật chưa nằm trong smoke suite vì cần SQL Server cùng dữ liệu test được seed.
- Kết quả pass/fail được ghi nhận sau khi chạy `mvn clean verify`; không ghi trước kết quả dự kiến thành pass.
