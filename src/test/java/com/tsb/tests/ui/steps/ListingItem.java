package com.tsb.tests.ui.steps;

import com.tsb.tests.ui.pages.ListingPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ListingItem {

    private final ListingPage listingPage = new ListingPage();

    @Given("I click on start a listing")
    public void iClickOnStartAListing() {
        listingPage.clickStartAListing();
    }

    @When("I logging in with username {string} and password {string}")
    public void iLoggingInWithUsernameAndPassword(String string, String string2) throws InterruptedException {
        listingPage.switchToLoginFrame();
        listingPage.fillCredentials(string, string2);
    }

    @And("I click on login button")
    public void iLoginUsingCredentials() {
        listingPage.clickLoginButton();
        listingPage.switchToDefaultContent();
    }

    @Then("I should see a login error page")
    public void iShouldSeeALoginErrorPage() {
            listingPage.hasError();
        }


}
