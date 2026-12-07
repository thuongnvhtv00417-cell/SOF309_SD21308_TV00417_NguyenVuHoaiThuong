package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.LoginPage;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(UiScreenshotListener.class)
public class LoginE2ETest {
    private static final EmbeddedTomcatTestServer SERVER = new EmbeddedTomcatTestServer();

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeSuite(alwaysRun = true)
    public void startApplication() throws Exception {
        SERVER.start();
    }

    @AfterSuite(alwaysRun = true)
    public void stopApplication() throws Exception {
        SERVER.stop();
    }

    @BeforeMethod(alwaysRun = true)
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1440,1000");
        if (System.getenv("CI") != null) {
            options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Test(groups = "smoke")
    public void shouldRenderLoginPage() {
        openLoginPage();

        Assert.assertEquals(loginPage.getRoleTabCount(), 6);
        Assert.assertEquals(loginPage.getRoleTitle(), "Đăng nhập Cư dân");
    }

    @Test(groups = "smoke", dataProvider = "incompleteCredentials",
            dependsOnMethods = "shouldRenderLoginPage")
    public void shouldShowValidationWhenCredentialsAreIncomplete(String username, String password) {
        openLoginPage();
        loginPage.login(username, password);

        String message = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ignored -> loginPage.getErrorMessage());
        Assert.assertTrue(message.contains("Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu."));
    }

    @Test(groups = "smoke", dataProvider = "roles", dependsOnMethods = "shouldRenderLoginPage")
    public void shouldSwitchLoginRole(String role, String expectedTitle) {
        openLoginPage();
        loginPage.selectRole(role);

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ignored -> loginPage.isRoleSelected(role));
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ignored -> expectedTitle.equals(loginPage.getRoleTitle()));
        Assert.assertTrue(loginPage.isRoleSelected(role));
    }

    @Test(groups = "smoke")
    public void shouldTogglePasswordVisibility() {
        openLoginPage();
        Assert.assertEquals(loginPage.getPasswordInputType(), "password");

        loginPage.togglePasswordVisibility();
        Assert.assertEquals(loginPage.getPasswordInputType(), "text");

        loginPage.togglePasswordVisibility();
        Assert.assertEquals(loginPage.getPasswordInputType(), "password");
    }

    @DataProvider(name = "roles")
    public Object[][] roles() {
        return new Object[][]{
            {"cudan", "Đăng nhập Cư dân"},
            {"letan", "Đăng nhập Lễ tân"},
            {"kythuat", "Đăng nhập Kỹ thuật"},
            {"ketoan", "Đăng nhập Kế toán"},
            {"baove", "Đăng nhập Bảo vệ"},
            {"banquanly", "Đăng nhập Ban quản lý"}
        };
    }

    @DataProvider(name = "incompleteCredentials")
    public Object[][] incompleteCredentials() {
        return new Object[][]{
            {"", "secret"},
            {"resident.101", ""},
            {"staff.letan", ""},
            {"", ""}
        };
    }

    public WebDriver getDriver() {
        return driver;
    }

    private void openLoginPage() {
        driver.get(SERVER.getBaseUrl() + "/dang-nhap");
    }
}
