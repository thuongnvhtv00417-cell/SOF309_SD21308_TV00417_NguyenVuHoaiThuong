package com.poly.sof309.ui.tests;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public final class UiScreenshotListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (!(instance instanceof LoginE2ETest test)) {
            return;
        }

        WebDriver driver = test.getDriver();
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return;
        }

        String directory = System.getProperty("test.screenshots", "target/screenshots");
        String method = result.getMethod().getMethodName().replaceAll("[^A-Za-z0-9._-]", "_");
        Path file = Path.of(directory, method + "-" + System.currentTimeMillis() + ".png");
        try {
            Files.createDirectories(file.getParent());
            Files.write(file, screenshotDriver.getScreenshotAs(OutputType.BYTES));
        } catch (IOException e) {
            throw new IllegalStateException("Unable to save failure screenshot to " + file, e);
        }
    }
}
