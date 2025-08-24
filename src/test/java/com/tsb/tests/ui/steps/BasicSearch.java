package com.tsb.tests.ui.steps;

import com.tsb.tests.ui.pages.SearchPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BasicSearch {

    private final SearchPage searchPage = new SearchPage();

    @Given("I am on the home page")
    public void iAmOnTheHomePage() {
        searchPage.open();
    }

    @When("I am basic searching {string}")
    public void iAmBasicSearchingComputers(String string) {
        searchPage.search(string);
    }

    @Then("I click on search button")
    public void iClickOnSearchButton() {
        searchPage.clickSearchButton();
    }
}
