# Nhật ký AI: GitHub Actions

## 1. Ngữ cảnh và mục tiêu
- Workflow cũ chạy `mvn clean test`, trong khi module đó không build ứng dụng trong `src/` và không chạy Selenium.

## 2. Prompt đã gửi
> "giúp t làm tuần 1-5 để t nộp cho thầy chạy cho thầy coi"

## 3. Kết quả hỗ trợ
- Workflow thiết lập JDK 25 và Chrome trên Ubuntu.
- CI chạy `mvn --batch-mode clean verify` để compile/test ứng dụng, đóng gói WAR và chạy TestNG/Selenium smoke suite.
- Artifact lưu Surefire, Failsafe và ảnh chụp test lỗi.

## 4. Việc cần xác nhận trước khi nộp
- Workflow xanh chỉ được xác nhận sau khi push lên GitHub và xem tab Actions.
- Tải artifact `test-execution-results` từ lần chạy thực tế; không dùng kết quả chạy local thay cho trạng thái remote.
