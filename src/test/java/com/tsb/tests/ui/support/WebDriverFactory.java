package com.tsb.tests.ui.support;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class WebDriverFactory {
    /** High-level entry: create based on -Dbrowser and -Dheadless flags. */
    public static WebDriver createFromSystemProps() {
        String browser  = System.getProperty("browser", "chrome").trim().toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        return switch (browser) {
            case "firefox" -> newFirefox(headless);
            case "edge"    -> newEdge(headless);
            default        -> newChrome(headless); // chrome is default
        };
    }
    /** ---- Per-browser builders (simple and explicit) ---- */
    public static WebDriver newChrome(boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions co = new ChromeOptions();
        if (headless) co.addArguments("--headless=new");
        co.addArguments("--start-maximized");
        return new ChromeDriver(co);
    }
    public static WebDriver newFirefox(boolean headless) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions fo = new FirefoxOptions();
        if (headless) fo.addArguments("-headless");
        WebDriver d = new FirefoxDriver(fo);
        d.manage().window().maximize();
        return d;
    }
    public static WebDriver newEdge(boolean headless) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions eo = new EdgeOptions();
        if (headless) eo.addArguments("--headless=new");
        WebDriver d = new EdgeDriver(eo);
        d.manage().window().maximize();
        return d;
    }

}
