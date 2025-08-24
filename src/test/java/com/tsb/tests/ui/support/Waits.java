package com.tsb.tests.ui.support;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Waits {
    private final WebDriver driver;
    private final WebDriverWait wait;
    // default timeout = 10 sec (override with -Dwait.timeout=20)
    public Waits(WebDriver driver) {
        int timeout = Integer.parseInt(System.getProperty("wait.timeout", "10"));
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }
    /** Wait until element is visible */
    public WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    /** Wait until element is clickable */
    public WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    /** Wait until element disappears */
    public boolean invisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    /** Click with wait */
    public void click(By locator) {
        clickable(locator).click();
    }
    /** Type text with wait */
    public void type(By locator, String text) {
        WebElement el = visible(locator);
        el.clear();
        el.sendKeys(text);
    }
}
