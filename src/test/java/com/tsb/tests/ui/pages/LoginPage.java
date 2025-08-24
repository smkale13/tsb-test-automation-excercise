package com.tsb.tests.ui.pages;

import com.tsb.tests.ui.support.Driver;
import com.tsb.tests.ui.support.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver d = Driver.getDriver();
    private final Waits wait = new Waits(d);
    // Header/login entry + form fields (adjust if DOM differs)
    private final By headerLoginLink = By.xpath("//nav[@aria-label='navigation bar']//ul[contains(@class,'member-options-list')]/li[.//tm-shell-mtm-or-log-in]//a[(contains(@href,'modal:login') or normalize-space()='Log in')]");
    private final By email = By.xpath("//form[@id='SignInForm']//input[@id='Email']");
    private final By password = By.xpath("//form[@id='SignInForm']//input[@id='Password']");
    private final By login = By.xpath("//button[@id='SignIn' and @value='login']");
    private final By error = By.xpath("//h1[text()=\"Your account isn't enabled yet.\"]");

    /** Navigate to the login page (from home) */
    public void open(){
        // if Hooks already navigates to baseUrl, just click header login
        wait.click(headerLoginLink);
        System.out.println("Opened login page");
    }

    public void switchToLoginFrame() {
        WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe.tm-auth-service-login-iframe__iframe")
        ));
    }
    public void switchToDefaultContent() {
        d.switchTo().defaultContent();;
    }
    public void fillCredentials(String user, String pass) {
        wait.type(email, user);
        wait.type(password, pass);
    }

    public void clickLoginButton() {
        wait.click(login);
    }
    public void hasError() {
        // Check if the specific error element exists and is visible
        if (!d.findElements(error).isEmpty()) {
            d.findElement(error).isDisplayed();
        }
    }
}
