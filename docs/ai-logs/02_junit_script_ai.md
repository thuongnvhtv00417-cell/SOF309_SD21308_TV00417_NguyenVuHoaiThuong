# Minh chứng sử dụng AI viết Unit Test (JUnit 5) - SOF309

## 1. Thông tin chung
- **Mục tiêu:** Xây dựng bộ kiểm thử đơn vị (Unit Test) cho chức năng xác thực tài khoản (`AuthControllerTest.java`).
- **Kỹ thuật áp dụng:** Parameterized Test (`@CsvSource`), Exception Testing (`assertThrows`), Timeout Testing (`@Timeout`).

## 2. Prompt sử dụng
> "Viết class JUnit 5 test cho AuthService trong Java với 3 kịch bản:
> 1. Dùng @ParameterizedTest và @CsvSource để kiểm tra biên dữ liệu đầu vào của hàm validateRegister(username, password) gồm các trường hợp: rỗng, dưới 5 ký tự, mật khẩu dưới 8 ký tự và hợp lệ.
> 2. Dùng assertThrows để kiểm tra ngoại lệ DuplicateUserException khi đăng ký trùng tài khoản 'admin'.
> 3. Dùng @Timeout giới hạn 2 giây để đảm bảo hàm xử lý dữ liệu không bị treo."

## 3. Kết quả thực thi
- Bản test ban đầu dùng `AuthService` và `DuplicateUserException` chỉ nằm trong source test; chúng không gọi luồng xác thực production. Kết quả pass của các test giả này không được dùng làm bằng chứng kiểm thử controller.
- Khi rà soát theo checklist, đã bỏ test double đó và thay bằng `AuthControllerTest` dùng DAO mock nhưng gọi `LoginServlet` thật. Các nhánh tài khoản không tồn tại/bị khóa, mật khẩu sai, sai vai trò, cư dân chưa có căn hộ và đăng nhập cư dân thành công đều được kiểm tra.
- `assertThrows` được giữ ở `SaoKeParserTest` để kiểm tra lỗi nghiệp vụ thật khi CSV thiếu header bắt buộc; `@ParameterizedTest`/`@CsvSource` kiểm tra validation form trong `LoginServletTest`.
- Sau thay đổi, `mvn --batch-mode -pl application -am test` chạy 19 test, 0 lỗi.