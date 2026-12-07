# BỘ KỊCH BẢN KIỂM THỬ POLYBUILDING (TEST CASES)

| Test Case ID | Chức năng | Mô tả ca kiểm thử | Loại | Cách kiểm tra | Kết quả mong đợi | Trạng thái |
| :---: | :--- | :--- | :---: | :--- | :--- | :---: |
| TC_AUTH_01 | Login servlet | Bỏ trống tên đăng nhập | Negative | JUnit gọi POST `/login` với tên đăng nhập rỗng | Trả JSON thất bại và yêu cầu nhập đủ thông tin; không gọi DB | Automated |
| TC_AUTH_02 | Login servlet | Bỏ trống mật khẩu | Negative | JUnit gọi POST `/login` với mật khẩu rỗng | Trả JSON thất bại và yêu cầu nhập đủ thông tin; không gọi DB | Automated |
| TC_AUTH_03 | Login routing | Từng loại vai trò được điều hướng đúng | Positive | JUnit kiểm tra cư dân, BQL, bốn bộ phận NV và vai trò không xác định | URL đúng theo vai trò; vai trò lạ về trang giới thiệu | Automated |
| TC_AUTH_04 | Password | Xác minh BCrypt | Positive/Negative | JUnit tạo hash rồi xác minh mật khẩu đúng và sai | Hash không phải mật khẩu thô; đúng pass, sai fail | Automated |
| TC_AUTH_05 | Login servlet | Tài khoản không tồn tại | Negative | Gọi servlet thật với DAO mock không tìm thấy tài khoản | Trả JSON thất bại; không tra hồ sơ cư dân | Automated |
| TC_AUTH_06 | Login servlet | Tài khoản bị khóa | Negative | Gọi servlet thật với tài khoản trạng thái `Khoa` | Từ chối đăng nhập trước khi kiểm tra mật khẩu | Automated |
| TC_AUTH_07 | Login servlet | Mật khẩu sai hoặc chọn sai vai trò | Negative | Gọi servlet thật với DAO mock và dữ liệu không khớp | Trả JSON thất bại, không tạo session | Automated |
| TC_AUTH_08 | Login servlet | Cư dân chưa gán căn hộ | Negative | DAO mock trả về hồ sơ cư dân không tồn tại | Từ chối đăng nhập và nêu yêu cầu liên hệ BQL | Automated |
| TC_AUTH_09 | Login servlet | Đăng nhập cư dân hợp lệ | Positive | DAO mock trả tài khoản/hồ sơ hợp lệ; kiểm tra session và URL | Tạo đúng session attributes và redirect cư dân | Automated |
| TC_FIN_01 | Đối soát | Đọc CSV có nội dung chứa dấu phẩy | Positive | JUnit phân tích sao kê có dữ liệu tiếng Việt được quote | Ngày, số tiền, nội dung được đọc chính xác | Automated |
| TC_FIN_02 | Đối soát | Bỏ qua giao dịch 0 và ghi nhận ngày lỗi | Negative | JUnit đưa vào dòng số tiền 0 và ngày không hợp lệ | Dòng 0 bị bỏ qua; ngày sai được đếm lỗi | Automated |
| TC_FIN_03 | Đối soát | Thiếu header bắt buộc | Negative | `assertThrows` khi parser nhận CSV không có header ngày giao dịch | Ném lỗi nghiệp vụ với thông báo cột còn thiếu | Automated |
| TC_UI_01 | Login UI | Tải trang đăng nhập | Positive | TestNG/Selenium mở `/dang-nhap` trên Tomcat nhúng | Trang hiển thị tiêu đề và đủ 6 lựa chọn vai trò | Automated |
| TC_UI_02 | Login UI | Nhiều bộ thông tin đăng nhập thiếu trường | Negative | Selenium DataProvider lặp các trường hợp thiếu username/password | Hiện thông báo validation; không cần SQL Server | Automated |
| TC_UI_03 | Login UI | Chọn vai trò | Positive | TestNG DataProvider kiểm tra đủ 6 vai trò | Tab được chọn và tiêu đề giao diện đổi tương ứng | Automated |
| TC_UI_04 | Login UI | Hiện/ẩn mật khẩu | Positive | Selenium bấm nút con mắt hai lần | Kiểu input đổi password → text → password | Automated |

> `Automated` nghĩa là test tương ứng đã có trong repo; kết quả pass/fail được xác nhận bằng Maven và báo cáo runner. `RegisterPage` và `CrudPage` là Page Object gắn với màn hình cấp/quản lý tài khoản của Ban quản lý; chúng chưa có E2E chạy vì cần phiên đăng nhập và SQL fixture. Không có luồng đăng ký tự phục vụ trong đặc tả nghiệp vụ.

## Kết quả chạy gần nhất

- JUnit gần nhất sau cập nhật: 19 passed, 0 failed, 0 errors.
- UI smoke suite hiện có 12 ca (bao gồm 4 credential cases và 6 role cases); chưa xác minh lại sau khi mở rộng.
- Lần full verify trước đây: 19 unit + 9 UI pass. GitHub Actions run `46829738990` xanh trên commit cũ, chưa xác minh các thay đổi chưa push.
- Báo cáo chi tiết: `application/target/surefire-reports/` và `ui-tests/target/failsafe-reports/`.

