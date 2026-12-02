package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * =========================================================================
 * [Y4] MẪU PAGE OBJECT MODEL (POM) CHO TRANG ĐĂNG NHẬP
 * Class này chỉ quản lý các phần tử (Locator) và hành động trên trang Web.
 * =========================================================================
 */
public class LoginPage {
    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BUTTON = By.id("btnSubmitLogin");
    private static final By ERROR_MESSAGE = By.cssSelector("#errorBanner span");
    private static final By ROLE_TABS = By.cssSelector(".role-tab");

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public void enterUsername(String username) {
        driver.findElement(USERNAME).clear();
        driver.findElement(USERNAME).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(PASSWORD).clear();
        driver.findElement(PASSWORD).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(LOGIN_BUTTON).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return driver.findElement(ERROR_MESSAGE).getText();
    }

    public int getRoleTabCount() {
        return driver.findElements(ROLE_TABS).size();
    }

    public void selectRole(String role) {
        driver.findElement(By.cssSelector(".role-tab[data-role='" + role + "']")).click();
    }

    public boolean isRoleSelected(String role) {
        String classes = driver.findElement(By.cssSelector(".role-tab[data-role='" + role + "']"))
                .getAttribute("class");
        return classes != null && classes.contains("active");
    }

    public String getRoleTitle() {
        return driver.findElement(By.id("formTitle")).getText();
    }

    public void togglePasswordVisibility() {
        driver.findElement(By.id("eyeToggle")).click();
    }

    public String getPasswordInputType() {
        return driver.findElement(PASSWORD).getAttribute("type");
    }
}
