package com.poly.sof309.ui.pages;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for the Ban Quản lý account-issuance form, not public self-service registration.
 */
public final class RegisterPage {
    private static final By OPEN_FORM = By.cssSelector("[data-bs-target='#createAccountModal']");
    private static final By FORM = By.id("createAccountForm");
    private static final By USERNAME = By.id("newTenDangNhap");
    private static final By PASSWORD = By.id("newMatKhau");
    private static final By ROLE = By.id("newVaiTro");
    private static final By APARTMENT = By.id("newMaCanHo");
    private static final By RESIDENT_TYPE = By.id("newLoaiCuDan");
    private static final By DEPARTMENT = By.id("newBoPhanCode");
    private static final By FULL_NAME = By.id("newHoTen");
    private static final By PHONE = By.id("newSoDienThoai");
    private static final By EMAIL = By.id("newEmail");
    private static final By SUBMIT = By.cssSelector("#createAccountForm button[type='submit']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void open(String applicationBaseUrl) {
        driver.get(applicationBaseUrl + "/banquanly/tai-khoan");
        wait.until(ExpectedConditions.elementToBeClickable(OPEN_FORM));
    }

    public void openAccountForm() {
        driver.findElement(OPEN_FORM).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(FORM));
    }

    public void enterUsername(String username) {
        replaceText(USERNAME, username);
    }

    public void enterPassword(String password) {
        replaceText(PASSWORD, password);
    }

    public void selectRole(String role) {
        new Select(driver.findElement(ROLE)).selectByValue(role);
    }

    public void selectApartment(String apartmentId) {
        new Select(driver.findElement(APARTMENT)).selectByValue(apartmentId);
    }

    public void selectResidentType(String residentType) {
        new Select(driver.findElement(RESIDENT_TYPE)).selectByValue(residentType);
    }

    public void selectDepartment(String department) {
        new Select(driver.findElement(DEPARTMENT)).selectByValue(department);
    }

    public void enterFullName(String fullName) {
        replaceText(FULL_NAME, fullName);
    }

    public void enterPhone(String phone) {
        replaceText(PHONE, phone);
    }

    public void enterEmail(String email) {
        replaceText(EMAIL, email);
    }

    public String submit() {
        driver.findElement(SUBMIT).click();
        Alert result = wait.until(ExpectedConditions.alertIsPresent());
        String message = result.getText();
        result.accept();
        return message;
    }

    private void replaceText(By locator, String value) {
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(value);
    }
}
