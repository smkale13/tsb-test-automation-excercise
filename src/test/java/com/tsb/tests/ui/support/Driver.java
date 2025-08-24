package com.tsb.tests.ui.support;
import org.openqa.selenium.WebDriver;
public class Driver {
    // Single WebDriver instance (shared in tests)
    private static WebDriver driver;
    // Prevent creating Driver objects (static-only class)
    private Driver() {}
    // Getter method
    public static WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized! Call setDriver() first.");
        }
        return driver;
    }
    // Setter method
    public static void setDriver(WebDriver webDriver) {
        driver = webDriver;
    }
    // Quit and clean up
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
