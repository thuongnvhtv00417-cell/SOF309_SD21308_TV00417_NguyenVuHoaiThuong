# BỘ KỊCH BẢN KIỂM THỬ POLYBUILDING (TEST CASES)

| Test Case ID | Chức năng | Mô tả ca kiểm thử | Loại | Cách kiểm tra | Kết quả mong đợi | Trạng thái |
| :---: | :--- | :--- | :---: | :--- | :--- | :---: |
| TC_AUTH_01 | Login servlet | Bỏ trống tên đăng nhập | Negative | JUnit gọi POST `/login` với tên đăng nhập rỗng | Trả JSON thất bại và yêu cầu nhập đủ thông tin; không gọi DB | Automated |
| TC_AUTH_02 | Login servlet | Bỏ trống mật khẩu | Negative | JUnit gọi POST `/login` với mật khẩu rỗng | Trả JSON thất bại và yêu cầu nhập đủ thông tin; không gọi DB | Automated |
| TC_AUTH_03 | Login routing | Từng loại vai trò được điều hướng đúng | Positive | JUnit kiểm tra cư dân, BQL, bốn bộ phận NV và vai trò không xác định | URL đúng theo vai trò; vai trò lạ về trang giới thiệu | Automated |
| TC_AUTH_04 | Password | Xác minh BCrypt | Positive/Negative | JUnit tạo hash rồi xác minh mật khẩu đúng và sai | Hash không phải mật khẩu thô; đúng pass, sai fail | Automated |
| TC_FIN_01 | Đối soát | Đọc CSV có nội dung chứa dấu phẩy | Positive | JUnit phân tích sao kê có dữ liệu tiếng Việt được quote | Ngày, số tiền, nội dung được đọc chính xác | Automated |
| TC_FIN_02 | Đối soát | Bỏ qua giao dịch 0 và ghi nhận ngày lỗi | Negative | JUnit đưa vào dòng số tiền 0 và ngày không hợp lệ | Dòng 0 bị bỏ qua; ngày sai được đếm lỗi | Automated |
| TC_UI_01 | Login UI | Tải trang đăng nhập | Positive | TestNG/Selenium mở `/dang-nhap` trên Tomcat nhúng | Trang hiển thị tiêu đề và đủ 6 lựa chọn vai trò | Automated |
| TC_UI_02 | Login UI | Gửi form trống | Negative | Selenium bấm đăng nhập khi hai trường trống | Hiện thông báo validation ở giao diện | Automated |
| TC_UI_03 | Login UI | Chọn vai trò | Positive | TestNG DataProvider kiểm tra đủ 6 vai trò | Tab được chọn và tiêu đề giao diện đổi tương ứng | Automated |
| TC_UI_04 | Login UI | Hiện/ẩn mật khẩu | Positive | Selenium bấm nút con mắt hai lần | Kiểu input đổi password → text → password | Automated |

> “Automated” nghĩa là đã có test tự động trong repo; kết quả pass/fail chính thức do `mvn clean verify` và báo cáo Failsafe ghi nhận. Bộ smoke hiện không kiểm thử xác thực DB thành công hoặc CRUD cần SQL Server.

## Kết quả chạy gần nhất

- Lệnh: `mvn --batch-mode clean verify -Dwebdriver.chrome.driver=<đường-dẫn-chromedriver.exe>` trên Java 25.
- Unit tests: 19 passed, 0 failed.
- UI smoke tests: 9 passed, 0 failed, 0 skipped.
- Tổng: 28 tests passed. Báo cáo chi tiết: `application/target/surefire-reports/` và `ui-tests/target/failsafe-reports/`.
- GitHub Actions chưa được xác nhận; cần push code và kiểm tra run trên tab Actions.

