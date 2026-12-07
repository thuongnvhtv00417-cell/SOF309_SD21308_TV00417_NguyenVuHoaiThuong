package com.poly.sof309.ui.pages;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for account listing and status/password actions in Ban Quản lý.
 */
public final class CrudPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public CrudPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void open(String applicationBaseUrl) {
        driver.get(applicationBaseUrl + "/banquanly/tai-khoan");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("table tbody")));
    }

    public boolean hasAccount(String username) {
        return !driver.findElements(By.id("switch_" + username)).isEmpty();
    }

    public boolean isAccountActive(String username) {
        return accountToggle(username).isSelected();
    }

    public void setAccountActive(String username, boolean active) {
        WebElement toggle = accountToggle(username);
        if (toggle.isSelected() != active) {
            toggle.click();
            String expectedLabel = active ? "Hoạt động" : "Khoá";
            wait.until(ExpectedConditions.textToBe(By.id("lbl_" + username), expectedLabel));
        }
    }

    public String resetPassword(String username) {
        WebElement row = accountToggle(username).findElement(By.xpath("./ancestor::tr"));
        row.findElement(By.cssSelector("button[onclick^='resetPassword(']")).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();

        Alert result = wait.until(ExpectedConditions.alertIsPresent());
        String message = result.getText();
        result.accept();
        return message;
    }

    private WebElement accountToggle(String username) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.id("switch_" + username)));
    }
}
