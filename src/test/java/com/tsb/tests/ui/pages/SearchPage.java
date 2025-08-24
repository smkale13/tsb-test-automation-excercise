package com.tsb.tests.ui.pages;

import com.tsb.tests.ui.support.Driver;
import com.tsb.tests.ui.support.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchPage {
    private final WebDriver d = Driver.getDriver();
    private final Waits wait = new Waits(d);
    // Header/login entry + form fields (adjust if DOM differs)
    private final By search = By.xpath("//input[@id='search']");
    private final By searchButton = By.xpath("//button[normalize-space(text())='Search']");


    public void open(){
        // if Hooks already navigates to baseUrl, just click header login
        wait.click(search);
        System.out.println("Loading Search box");
    }

    public void search(String searchText) {
        wait.type(search, searchText);
    }

    public void clickSearchButton() {
        wait.click(searchButton);
    }
}
