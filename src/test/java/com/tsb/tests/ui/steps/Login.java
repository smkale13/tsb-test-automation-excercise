package com.tsb.tests.ui.steps;

import com.tsb.tests.ui.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class Login {
    private final LoginPage loginPage = new LoginPage();

    @Given("I am on the login page")
    public void i_am_on_the_login_page() throws InterruptedException {
        loginPage.open();
    }

    @When("I log in with username {string} and password {string}")
    public void i_log_in_with_username_and_password(String string, String string2) throws InterruptedException {
        loginPage.switchToLoginFrame();
        loginPage.fillCredentials(string, string2);
    }

    @And("I click on sign in button")
    public void i_click_on_sign_in_button() {
        loginPage.clickLoginButton();
        loginPage.switchToDefaultContent();
    }

    @Then("I should see a login error")
    public void i_should_see_a_login_error() {
        loginPage.hasError();
    }
}
