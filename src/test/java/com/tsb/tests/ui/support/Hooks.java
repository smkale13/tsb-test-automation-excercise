package com.tsb.tests.ui.support;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class Hooks {
    @Before
    public void setUp() {
        System.out.println("Setting up driver...");
        // Create a driver (from your factory) and register it in Driver.java
        WebDriver wd = WebDriverFactory.createFromSystemProps(); // chrome by default
        Driver.setDriver(wd);
        // Basic, easy-to-understand timeouts (you can tune or move to a Waits helper)
        wd.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wd.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        // Open base URL (override with: -DbaseUrl=https://... )
        String baseUrl = System.getProperty("baseUrl", "https://www.tmsandbox.co.nz/");
        wd.get(baseUrl);
        // Maximize for consistency
        wd.manage().window().maximize();
    }
    @After
    public void tearDown(Scenario scenario) {
        try {
            // Attach a screenshot on failure (shows up in Cucumber/Allure reports)
            if (scenario.isFailed()) {
                WebDriver wd = Driver.getDriver();
                byte[] png = ((TakesScreenshot) wd).getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", "failed-screenshot");
            }
        } catch (Exception ignored) {
            // ignore any attach errors so teardown always continues
        } finally {
            Driver.quitDriver();
        }
    }
}
