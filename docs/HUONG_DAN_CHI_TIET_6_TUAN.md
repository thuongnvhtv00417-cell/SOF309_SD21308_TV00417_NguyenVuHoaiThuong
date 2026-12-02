# CẨM NANG HƯỚNG DẪN CHI TIẾT 6 TUẦN THỰC HIỆN ASSIGNMENT
## MÔN HỌC: SOF309 - KIỂM THỬ NÂNG CAO CÙNG AI
> **Phương pháp tiếp cận:** *Assignment-Centric (Tập trung toàn lực vào Assignment)*  
> **Kế thừa tinh hoa:** Tích hợp toàn bộ kỹ thuật kiểm thử cốt lõi từ 8 bài Lab của môn Kiểm thử nâng cao vào dự án Web cá nhân  
> **Giảng viên hướng dẫn:** ThS. Trần Quang Bình (binhtq7 - Thầy Mười Giáo)

---

## 📌 PHẦN I. TỔNG QUAN LỘ TRÌNH 6 TUẦN (MACRO VIEW)

```mermaid
flowchart TD
    W1["<b>📅 TUẦN 1 (02/11 - 08/11): KHỞI TẠO REPO CÁ NHÂN & ĐẶC TẢ NGHIỆP VỤ BẰNG AI RAG (Y1 & Y2)</b><br>──────────────────────────────────────────────────────────────────────────────────────────────────<br>• Bấm 'Use this template', tích hợp mã nguồn Web cá nhân vào src/main/ và xác nhận chạy mượt local<br>• Viết đặc tả docs/SPECIFICATIONS.md, dùng prompt AI RAG sinh Test Plan & Bộ Test Case chi tiết<br>• 🎯 Sản phẩm nghiệm thu: Link GitHub Repo cá nhân + File TEST_PLAN.md & TEST_CASES.md"]
    -->
    W2["<b>📅 TUẦN 2 (09/11 - 15/11): VIẾT UNIT TEST CONTROLLER VỚI JUNIT 5 NÂNG CAO (Y3)</b><br>──────────────────────────────────────────────────────────────────────────────────────────────────<br>• Viết Unit Test cho Controller trong thư mục src/test/java/.../controllers/<br>• Áp dụng Parameterized Test (@ParameterizedTest + @CsvSource) kiểm tra các giá trị biên Form<br>• Áp dụng Exception Testing (assertThrows) bắt lỗi nghiệp vụ trùng lặp dữ liệu & Timeout<br>• 🎯 Sản phẩm nghiệm thu: Lệnh 'mvn test' đạt 100% Pass + File docs/ai-logs/01_test_design_ai.md"]
    -->
    W3["<b>📅 TUẦN 3 (16/11 - 22/11): XÂY DỰNG KHUNG SELENIUM PAGE OBJECT MODEL CƠ BẢN (Y4 - P1)</b><br>──────────────────────────────────────────────────────────────────────────────────────────────────<br>• Phân tách kiến trúc POM chuẩn: Thư mục pages/ (quản lý Locator) và tests/ (kịch bản test UI)<br>• Xây dựng các Page Classes: LoginPage.java, RegisterPage.java, ProductPage.java<br>• Sử dụng WebDriverWait xử lý bất đồng bộ khi tương tác DOM, tuyệt đối không dùng Thread.sleep()<br>• 🎯 Sản phẩm nghiệm thu: Kịch bản Selenium mở Chrome chạy tự động mượt mà trên máy local"]
    -->
    W4["<b>📅 TUẦN 4 (23/11 - 29/11): NÂNG CẤP TESTNG - GROUPS, DATA-DRIVEN & CHỤP ẢNH LỖI (Y4 - P2)</b><br>──────────────────────────────────────────────────────────────────────────────────────────────────<br>• Phân nhóm kịch bản: Gắn nhãn @Test(groups = 'smoke') và thiết lập ràng buộc dependsOnMethods<br>• Data-Driven Testing: Dùng @DataProvider nạp danh sách tài khoản để tự động kiểm thử lặp<br>• Bắt sự kiện ITestListener: Tự động chụp ảnh màn hình lưu vào screenshots/ mỗi khi test fail<br>• 🎯 Sản phẩm nghiệm thu: File testng.xml hoàn chỉnh + Thư mục ảnh chụp lỗi screenshots/"]
    -->
    W5["<b>📅 TUẦN 5 (30/11 - 06/12): TỰ ĐỘNG HÓA CI/CD VỚI GITHUB ACTIONS & AI DEBUG (Y5 & Y6)</b><br>──────────────────────────────────────────────────────────────────────────────────────────────────<br>• Cấu hình file workflow .github/workflows/test.yml chạy tự động khi push hoặc pull request<br>• Chạy kiểm thử ở chế độ Chrome Headless (--headless=new) trên máy chủ ảo Ubuntu<br>• Tự động đóng gói và upload báo cáo kiểm thử & screenshots lên tab Artifacts<br>• 🎯 Sản phẩm nghiệm thu: Tab Actions trên GitHub sáng đèn Xanh (Pass) + File debug log AI"]
    -->
    W6["<b>📅 TUẦN 6 (07/12 - 10/12): AI CODE REVIEW, HOÀN THIỆN HỒ SƠ ĐIỂM A & BẢO VỆ (Y6)</b><br>──────────────────────────────────────────────────────────────────────────────────────────────────<br>• Đưa mã nguồn test cho AI review, tối ưu hóa selector và refactor cấu trúc mã nguồn<br>• Hoàn thiện đủ 6 file nhật ký minh chứng AI trong thư mục docs/ai-logs/ để đạt điểm A<br>• Soạn Slide thuyết trình (PowerPoint/PDF), diễn tập kịch bản demo và đóng gói nộp file zip<br>• 🎯 Sản phẩm nghiệm thu: File zip nộp bài + Slide thuyết trình sẵn sàng cho tuần bảo vệ"]

    classDef wideBox text-align:left,fill:#f8fafc,stroke:#4f46e5,stroke-width:2px;
    class W1,W2,W3,W4,W5,W6 wideBox;
```

---

## PHẦN II. HƯỚNG DẪN CHI TIẾT TỪNG TUẦN (STEP-BY-STEP)

---

### 🟢 TUẦN 1: KHỞI TẠO REPO, TÍCH HỢP WEB CŨ (Y1) & THIẾT KẾ TEST BẰNG AI (Y2)
* **Thời gian:** 02/11 – 08/11/2026
* **Mục tiêu hoàn thành:** Xong trọn vẹn **Y1** và khởi động **Y2**.

#### 1. Các bước thực hiện:
* **Bước 1.1:** Truy cập Repo của Thầy: [https://github.com/tqbinh1268/SOF309-Kiem-Thu-Nang-Cao-Cung-AI](https://github.com/tqbinh1268/SOF309-Kiem-Thu-Nang-Cao-Cung-AI). Nhấn nút xanh **Use this template** $\rightarrow$ đặt tên Repo `SOF309_<MÃ_LỚP>_<MSSV>_<HọTên>` ở chế độ **Public**.
* **Bước 1.2:** Clone repo về máy cá nhân và mở bằng IntelliJ IDEA / VS Code.
* **Bước 1.3 (Tích hợp Web cũ):**
  * Copy toàn bộ code Web Java từ kỳ trước dán vào: `src/main/java/` và `src/main/resources/`.
  * Khai báo source/resources/webapp và dependency thật của ứng dụng trong Maven module; repo này dùng Jakarta Servlet/JSP, Hibernate và SQL Server, không dùng Spring Boot/MySQL.
  * Deploy `application/target/polybuilding.war` lên Tomcat 11. Đăng nhập/CRUD cần SQL Server được cấu hình; UI smoke test có Tomcat nhúng riêng.
* **Bước 1.4 (Đặc tả nghiệp vụ):** Mở file `docs/SPECIFICATIONS.md`, mô tả chi tiết:
  * Các vai trò thực tế (Cư dân, BQL, Lễ tân, Kỹ thuật, Kế toán, Bảo vệ), đăng nhập, phân quyền và màn hình nghiệp vụ.
  * Các URL hiện có như `/dang-nhap`, `/login`, `/cudan/hoa-don`, `/letan/su-co`.
* **Bước 1.5 (Ứng dụng AI + RAG):** Copy nội dung `docs/SPECIFICATIONS.md` gửi cho AI (ChatGPT/Claude/Gemini) với prompt:
  > *"Bạn là QA Lead. Dưới đây là đặc tả nghiệp vụ dự án Web của tôi: [Dán nội dung]. Hãy áp dụng kỹ thuật Phân vùng tương đương và Phân tích giá trị biên để thiết kế Test Plan và Bộ Test Case chi tiết cho Controller và UI."*
* **Bước 1.6:** Lưu kết quả vào `docs/TEST_PLAN.md`, `docs/TEST_CASES.md` và lưu câu lệnh prompt vào `docs/ai-logs/01_test_design_ai.md`.

#### 2. Tiêu chí nghiệm thu Tuần 1:
- [ ] Repo cá nhân hiển thị trên GitHub đúng tên chuẩn.
- [ ] Ứng dụng Web khởi động thành công ở local không bị lỗi.
- [ ] Có đầy đủ 3 file: `docs/SPECIFICATIONS.md`, `docs/TEST_PLAN.md` và `docs/TEST_CASES.md`.
- [ ] **Hạn nộp Google Classroom:** Chủ Nhật (08/11) - Nộp link GitHub Repo cá nhân.

---

### 🟢 TUẦN 2: VIẾT UNIT TEST CONTROLLER VỚI JUNIT 5 NÂNG CAO (Y3)
* **Thời gian:** 09/11 – 15/11/2026
* **Mục tiêu hoàn thành:** Xong trọn vẹn **Y3** (Toàn bộ Unit test cho Controller chạy pass 100%).
* **Kỹ thuật kế thừa từ môn cũ:** Parameterized Test (Lab 2), Exception Testing & Timeout (Lab 3).

#### 1. Các bước thực hiện:
* **Bước 2.1:** Mở thư mục `src/test/java/com/poly/sof309/controllers/`. Tạo các class test tương ứng với Controller của web (Ví dụ: `AuthControllerTest.java`, `ProductControllerTest.java`).
* **Bước 2.2 (Parameterized Test):** Dùng `@ParameterizedTest` + `@CsvSource` để kiểm tra các tổ hợp tên đăng nhập/mật khẩu thiếu trên servlet `/login`; kiểm tra thêm các URL điều hướng cho từng vai trò.
* **Bước 2.3 (Exception Testing):** Dùng `assertThrows` với `SaoKeParser` khi file sao kê thiếu cột bắt buộc.
* **Bước 2.4 (Kiểm thử nghiệp vụ):** Kiểm tra BCrypt bằng mật khẩu đúng/sai và kiểm tra số tiền/ngày giao dịch của CSV; các test không cần SQL Server.
* **Bước 2.5 (Minh chứng AI):** Ghi chép prompt sinh unit test vào `docs/ai-logs/02_junit_script_ai.md`.

#### 2. Tiêu chí nghiệm thu Tuần 2:
- [ ] Chạy lệnh `mvn test -Dtest=*ControllerTest` tại Terminal: Kết quả báo **BUILD SUCCESS (100% Pass, không có Failure hay Error)**.
- [ ] Có áp dụng `@ParameterizedTest` và `assertThrows()`.
- [ ] **Hạn nộp Google Classroom:** Chủ Nhật (15/11) - Nộp link commit chứa mã nguồn Unit Test.

---

### 🟢 TUẦN 3: XÂY DỰNG SELENIUM PAGE OBJECT MODEL CƠ BẢN (Y4 - PHẦN 1)
* **Thời gian:** 16/11 – 22/11/2026
* **Mục tiêu hoàn thành:** Xây dựng khung tự động hoá giao diện Web bằng Selenium WebDriver theo mô hình chuẩn **Page Object Model (POM)**.

#### 1. Các bước thực hiện:
* **Bước 3.1 (Page Object):** `LoginPage.java` đóng gói locator đúng theo JSP Polybuilding (`username`, `password`, `btnSubmitLogin`, `errorBanner`, sáu tab vai trò) và các hành động trên trang.
* **Bước 3.2 (Tối ưu Locator & Wait):**
  * Ưu tiên dùng `By.id()`, `By.name()`. Nếu dùng XPath thì dùng XPath tương đối (ví dụ: `//button[@type='submit']`).
  * Sử dụng **`WebDriverWait`** để chờ phần tử sẵn sàng bấm (tránh dùng `Thread.sleep()` gây đơ luồng test):
    ```java
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(btnLogin));
    btn.click();
    ```
* **Bước 3.3 (Tạo Test Scripts):** Selenium mở trang JSP thật trên Tomcat nhúng, kiểm tra trang tải được, validation form trống và hành vi điều khiển giao diện. Không dùng tài khoản giả để tuyên bố đăng nhập DB thành công.

#### 2. Tiêu chí nghiệm thu Tuần 3:
- [ ] Chạy test Selenium ở máy local: Trình duyệt Chrome tự động bật lên, tự gõ phím, tự click chuột và hoàn thành luồng không bị crash.
- [ ] Tách biệt rõ ràng: Không viết chung Locator lẫn lộn trong Test Class (Bắt buộc tuân thủ POM).
- [ ] **Hạn nộp Google Classroom:** Chủ Nhật (22/11) - Nộp link commit phần Selenium cơ bản.

---

### 🟢 TUẦN 4: TESTNG NÂNG CAO - DATA-DRIVEN, GROUPS & CHỤP ẢNH LỖI (Y4 - PHẦN 2)
* **Thời gian:** 23/11 – 29/11/2026
* **Mục tiêu hoàn thành:** Nâng cấp kịch bản Selenium thành một Test Framework chuyên nghiệp, hoàn tất trọn vẹn **Y4**.
* **Kỹ thuật kế thừa từ môn cũ:** Test Groups & Phụ thuộc (Lab 5), DataProvider (Lab 6), Chụp ảnh lỗi & Listener (Lab 8).

#### 1. Các bước thực hiện:
* **Bước 4.1 (Groups & phụ thuộc):** Các bài Selenium gắn `groups = "smoke"`; validation và kiểm tra vai trò phụ thuộc vào bài tải trang thành công.
* **Bước 4.2 (DataProvider):** `@DataProvider` chạy cùng một kịch bản chọn vai trò cho đủ sáu role đang có trên trang đăng nhập; không cần thông tin đăng nhập giả.
* **Bước 4.3 (Tự động chụp ảnh màn hình khi Test thất bại - Lab 8 cũ):**
  Tạo class `TestListener` implements `ITestListener` để tự động lưu ảnh vào `screenshots/` mỗi khi có test fail:
  ```java
  public class TestListener implements ITestListener {
      @Override
      public void onTestFailure(ITestResult result) {
          TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
          File src = ts.getScreenshotAs(OutputType.FILE);
          File dest = new File("target/screenshots/" + result.getName() + "_" + System.currentTimeMillis() + ".png");
          FileUtils.copyFile(src, dest);
      }
  }
  ```
  Repo triển khai listener tại `ui-tests/src/test/java/com/poly/sof309/ui/tests/UiScreenshotListener.java`; suite TestNG ở `testng.xml`.
* **Bước 4.4:** Tạo file `testng.xml` ở thư mục gốc để quản lý toàn bộ các Suite và Listener trên.

#### 2. Tiêu chí nghiệm thu Tuần 4:
- [ ] Chạy file `testng.xml`: Toàn bộ kịch bản chạy tuần tự, test fail tự động có ảnh chụp trong thư mục `screenshots/`.
- [ ] Có file nhật ký `docs/ai-logs/03_selenium_pom_ai.md`.
- [ ] **Hạn nộp Google Classroom:** Chủ Nhật (29/11) - Nộp link commit chứa `testng.xml` và code Data-Driven.

---

### 🟢 TUẦN 5: TỰ ĐỘNG HÓA CI/CD VỚI GITHUB ACTIONS & DEBUG CÙNG AI (Y5 & Y6)
* **Thời gian:** 30/11 – 06/12/2026
* **Mục tiêu hoàn thành:** Xong trọn vẹn **Y5** (Pipeline chạy xanh trên GitHub) và thu thập minh chứng Debug AI (Y6).
* **Kỹ thuật kế thừa từ môn cũ:** Xuất báo cáo kiểm thử lên máy chủ (Lab 8 cũ).

#### 1. Các bước thực hiện:
* **Bước 5.1 (Cấu hình Headless Chrome):** Đảm bảo class thiết lập WebDriver có hỗ trợ cờ headless khi chạy trên môi trường CI:
  ```java
  ChromeOptions options = new ChromeOptions();
  if (System.getenv("CI") != null) {
      options.addArguments("--headless=new");
      options.addArguments("--no-sandbox");
      options.addArguments("--disable-dev-shm-usage");
  }
  ```
* **Bước 5.2 (Cấu hình GitHub Actions `.github/workflows/test.yml`):**
  Khai báo workflow tự động chạy group `smoke` và upload báo cáo lên Artifacts:
  ```yaml
  name: CI Automation Test Suite
  on: [push, pull_request]

  jobs:
    test:
      runs-on: ubuntu-latest
      steps:
      - name: Checkout Code
        uses: actions/checkout@v4

      - name: Set up JDK 25
        uses: actions/setup-java@v4
        with:
          java-version: '25'
          distribution: 'temurin'
          cache: maven

      - name: Run Smoke Tests
        run: mvn --batch-mode clean verify

      - name: Upload Test Report & Screenshots
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: test-execution-results
          path: |
            application/target/surefire-reports/
            ui-tests/target/failsafe-reports/
            ui-tests/target/screenshots/
  ```
* **Bước 5.3 (Thu thập minh chứng Debug bằng AI - Y6):**
  Mỗi khi gặp lỗi văng Exception (ví dụ: `ElementClickInterceptedException`, `TimeoutException`), sao chép đoạn log lỗi đó gửi cho AI. Lưu nội dung phân tích vào `docs/ai-logs/04_debug_logs_ai.md`.

#### 2. Tiêu chí nghiệm thu Tuần 5:
- [ ] Đẩy code lên GitHub $\rightarrow$ Tab **Actions** hiển thị dấu tích **Xanh lá cây (Success)**.
- [ ] Tải được file zip `test-execution-results` trong mục Artifacts của GitHub Actions.
- [ ] Có file nhật ký `docs/ai-logs/04_debug_logs_ai.md` và `docs/ai-logs/05_github_actions_ai.md`.
- [ ] **Hạn nộp Google Classroom:** Chủ Nhật (06/12) - Nộp link tab GitHub Actions sáng xanh.

---

### 🟢 TUẦN 6: AI CODE REVIEW, HOÀN THIỆN HỒ SƠ ĐIỂM A & BẢO VỆ (Y6)
* **Thời gian:** 07/12 – 10/12/2026
* **Mục tiêu hoàn thành:** Hoàn thiện 100% hồ sơ dự thi, sẵn sàng bước vào tuần bảo vệ đạt điểm 8.0 - 10.0.

#### 1. Các bước thực hiện:
* **Bước 6.1 (AI Code Review):** Gửi toàn bộ code kiểm thử cho AI yêu cầu review và tối ưu mã nguồn (ví dụ: tối ưu selector, bỏ code thừa, refactor cấu trúc). Ghi nhận nhật ký vào `docs/ai-logs/06_code_review_ai.md`.
* **Bước 6.2 (Kiểm tra hồ sơ minh chứng AI):** Đảm bảo thư mục `docs/ai-logs/` có đủ các file:
  * `01_test_design_ai.md`
  * `02_junit_script_ai.md`
  * `03_selenium_pom_ai.md`
  * `04_debug_logs_ai.md`
  * `05_github_actions_ai.md`
  * `06_code_review_ai.md`
* **Bước 6.3 (Soạn Slide thuyết trình):** Tạo file PowerPoint (tối đa 10 - 12 slides):
  * Slide 1: Thông tin sinh viên & Đề tài Web.
  * Slide 2: Kiến trúc kiểm thử (JUnit + Selenium POM + TestNG + CI/CD).
  * Slide 3: Kế hoạch kiểm thử & Bảng ma trận Test Case (Y2).
  * Slide 4: Kết quả chạy Unit Test & Parameterized Test (Y3).
  * Slide 5: Kịch bản Automation UI Selenium & Data-Driven (Y4).
  * Slide 6: Kết quả chạy trên GitHub Actions (Y5).
  * Slide 7: Minh chứng và trải nghiệm làm việc với AI (Y6).
* **Bước 6.4 (Đóng gói nộp bài):**
  Nén toàn bộ source code thành file zip: `<MSSV>_<HoTen>_SOF309_Assignment.zip` và nộp lên hệ thống theo yêu cầu của Giảng viên.

#### 2. Tiêu chí nghiệm thu Tuần 6:
- [ ] Toàn bộ 6 thẻ task trên GitHub Projects Board đã chuyển sang cột **Done**.
- [ ] Slide thuyết trình và file nén đã chuẩn bị sẵn sàng.
- [ ] **Hạn nộp cuối cùng:** Thứ 4 (09/12) - Nộp file zip và Slide trên Google Classroom / LMS.

---

## 🏆 TUẦN 7: BẢO VỆ ASSIGNMENT CHÍNH THỨC (11/12, 14/12, 16/12)
* Sinh viên trình chiếu Slide (3 - 5 phút).
* Chạy demo trực tiếp test script trên máy local và chiếu tab Actions trên GitHub (3 phút).
* Trả lời câu hỏi vấn đáp của Giảng viên về:
  1. *Cách phân tích giá trị biên trong Test Case của bạn.*
  2. *Giải thích cấu trúc Page Object Model và cách tổ chức Locator.*
  3. *Chỉ ra điểm nào AI làm sai mà bạn đã tự tay chỉnh sửa lại.*

