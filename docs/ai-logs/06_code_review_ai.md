# Nhật ký AI: Review mã kiểm thử UI và JUnit

## 1. Ngữ cảnh & phạm vi

Review tĩnh có giới hạn trên các bài kiểm thử JUnit trong `src/test/java/`, UI smoke tests trong `ui-tests/src/test/java/`, Page Object `LoginPage`, listener chụp ảnh và `testng.xml`. Đối chiếu với `docs/TEST_PLAN.md` và `docs/TEST_CASES.md` để phân biệt rõ kiểm thử hiện có với các luồng ngoài phạm vi.

Kết quả chạy local được cung cấp cho phiên này: JUnit 19/19 pass, Selenium/TestNG 9/9 pass. Đây là kết quả kiểm thử, không phải xác nhận tất cả nghiệp vụ đã được kiểm thử.

## 2. Yêu cầu review

> Review có giới hạn mã UI/JUnit hiện có; báo cáo điểm đáng chú ý, sửa đổi (nếu có) và các khoảng trống còn lại. Không suy diễn đăng nhập thành công, CRUD hoặc CI xanh nếu chưa có bằng chứng.

## 3. Kết quả review

- **Cấu hình chạy test:** JUnit và Selenium/TestNG được đặt ở module riêng (`application`, `ui-tests`), giúp Surefire/Failsafe chọn đúng runner. Trạng thái verified được cung cấp là 19 unit tests và 9 UI tests pass.
- **JUnit:** `LoginServletTest` bao phủ thông tin đăng nhập thiếu và ánh xạ URL theo vai trò; `AuthControllerTest` kiểm tra trực tiếp `AuthService` về validate, ngoại lệ trùng tài khoản và timeout; các test tiện ích bao phủ BCrypt và parser sao kê.
- **UI:** `LoginE2ETest` dùng Chrome headless, Tomcat nhúng và Page Object. Bộ smoke kiểm tra trang đăng nhập, form trống, sáu lựa chọn vai trò và hiện/ẩn mật khẩu. Listener lưu screenshot khi test thất bại.
- **Phát hiện về tên/phạm vi:** Dù tên là `AuthControllerTest`, các test trong lớp này gọi `AuthService` trực tiếp; đây là kiểm thử service, không phải kiểm thử HTTP/controller. Không nên dùng kết quả này để khẳng định luồng đăng ký qua giao diện hay endpoint đã được tích hợp kiểm thử.
- **Không phát hiện lỗi cần sửa** trong phạm vi đọc tĩnh; không thay đổi mã nguồn test hoặc ứng dụng trong lần review này.

## 4. Khoảng trống và giới hạn

- Không có bằng chứng trong smoke suite về đăng nhập thành công với SQL Server, phân quyền phiên đăng nhập hoặc CRUD có dữ liệu.
- Chưa có kiểm thử tích hợp HTTP cho đăng ký/xác thực; `AuthControllerTest` hiện chỉ gọi `AuthService`.
- Review không bao gồm kiểm thử bảo mật, hiệu năng, khả năng truy cập, dữ liệu SQL Server đã seed hay xác minh hành vi khi screenshot thất bại.
- Trạng thái mới nhất được cung cấp cho phiên này: GitHub Actions run `46829738990` đã thành công. Kết quả remote này được ghi nhận riêng với số liệu chạy local.

## 5. Kết luận

Phạm vi kiểm thử ban đầu phù hợp để chứng minh unit behavior đã chọn và smoke giao diện đăng nhập, nhưng test giả mang tên `AuthControllerTest` không kiểm tra production code. Phát hiện này được xử lý trong lần hoàn thiện checklist dưới đây. Workflow Actions thành công không mở rộng phạm vi các nghiệp vụ được kiểm thử.

## 6. Theo dõi sau review checklist

- Đã sửa phát hiện test giả: `AuthControllerTest` hiện gọi `LoginServlet` thật với DAO mock; các lớp `AuthService`/`DuplicateUserException` chỉ thuộc test đã được loại bỏ.
- Đã bổ sung `RegisterPage` cho form Ban quản lý cấp tài khoản và `CrudPage` cho danh sách/trạng thái/reset mật khẩu. Đây là quản trị cấp tài khoản, không thêm đăng ký tự phục vụ trái với đặc tả.
- `LoginE2ETest` hiện dùng DataProvider lặp các bộ thông tin đăng nhập thiếu trường; suite có 12 ca. Đã thử chạy lại nhưng ChromeDriver không khởi tạo được nên các tương tác UI chưa thực thi.
- JUnit gần nhất đạt 19/19. Kết quả Actions `46829738990` và lần full verify 19+9 là của commit cũ, không phải các thay đổi hiện tại.

## 7. Rà soát hoàn tất checklist tuần 1–6 (06/12/2026)

- Đối chiếu checklist với mã nguồn, cấu hình Maven/TestNG, workflow GitHub Actions, tài liệu, AI logs, slide và file ZIP. Các sản phẩm chính của tuần 1–6 đều hiện diện; các giới hạn kiểm thử DB và phạm vi UI đã được nêu trong Test Plan.
- Chạy `mvn --batch-mode verify`: JUnit đạt 19/19; Tomcat nhúng khởi chạy WAR và readiness request `/dang-nhap` trả HTTP 200. UI interactions chưa được xác minh; Windows Application Control chặn `selenium-manager.exe` khi Selenium khởi tạo ChromeDriver, trước khi các ca UI được thực thi. Không tắt/bỏ qua chính sách bảo vệ và không ghi nhận lần chạy này là UI pass.
- GitHub Actions run `46829738990` thuộc commit cũ; worktree hiện có thay đổi chưa được xác nhận trên remote. Chưa kết luận Actions/artifact của phiên bản hiện tại là xanh.
- Cập nhật trạng thái kiểm thử trong `README.md` và `docs/TEST_PLAN.md`. Không thay đổi logic ứng dụng hoặc test trong lần rà soát cuối này.
- Việc còn lại để xác nhận trọn vẹn: chạy UI suite với ChromeDriver được cấp phép trên môi trường phù hợp; đẩy phiên bản cần nộp lên GitHub và kiểm tra run/artifact mới; tự xác nhận triển khai Tomcat và kết nối SQL Server nếu giảng viên yêu cầu demo nghiệp vụ có dữ liệu thật.
