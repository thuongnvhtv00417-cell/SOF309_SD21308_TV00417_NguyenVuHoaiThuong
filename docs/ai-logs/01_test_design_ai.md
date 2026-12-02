# Nhật ký AI: Đặc tả và thiết kế kiểm thử

## 1. Ngữ cảnh và mục tiêu
- Yêu cầu: hoàn thiện các sản phẩm tuần 1–5 cho ứng dụng quản lý chung cư hiện có.
- Đã kiểm tra mã nguồn Servlet/JSP, cấu hình Maven, luồng đăng nhập, tài liệu và các test sẵn có.
- Phát hiện Maven ban đầu chỉ build module `demo`, không compile 100+ file Java của ứng dụng.

## 2. Prompt đã gửi
> "giúp t làm tuần 1-5 để t nộp cho thầy chạy cho thầy coi"

## 3. Kết quả hỗ trợ
- Đặc tả được cập nhật theo đúng Polybuilding, sáu vai trò và các nghiệp vụ hiện có.
- Test plan và test cases ghi rõ phần được kiểm thử tự động và giới hạn cần SQL Server.
- Tạo Maven module WAR để source tại `src/` được đưa vào reactor build.

## 4. Việc cần sinh viên xác nhận trước khi nộp
- Kiểm tra họ tên/MSSV và cấu hình SQL Server trong hồ sơ dự án.
- Chạy lại các lệnh trong README trên máy nộp bài và lưu kết quả GitHub Actions thực tế.
- Smoke tests không thay thế kiểm thử đăng nhập thành công hoặc CRUD với dữ liệu SQL Server.
