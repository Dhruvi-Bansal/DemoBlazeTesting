package com.demoblaze.stepdefinitions;

import static org.testng.Assert.assertTrue;

import com.demoblaze.pages.AuthPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.utils.DriverFactory;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private HomePage homePage;
    private AuthPage authPage;

    private void initializePages() {

        homePage = new HomePage(DriverFactory.getDriver());
        authPage = new AuthPage(DriverFactory.getDriver());
    }

    @When("the user opens the Login modal")
    public void the_user_opens_the_login_modal() {

        initializePages();

        homePage.clickLogin();
    }

    @When("the user enters login username {string}")
    public void the_user_enters_login_username(String username) {

        authPage.enterLoginUsername(username);
    }

    @When("the user enters login password {string}")
    public void the_user_enters_login_password(String password) {

        authPage.enterLoginPassword(password);
    }

    @When("the user clicks the Login button")
    public void the_user_clicks_the_login_button() {

        authPage.clickLogin();
    }

    @Then("the user should be logged in")
    public void the_user_should_be_logged_in() {

        String currentUrl = DriverFactory.getDriver().getCurrentUrl();

        assertTrue(
                currentUrl.contains("index.html"),
                "User was not logged in"
        );
    }

    @Then("the login should fail")
    public void the_login_should_fail() {

        String alertText = authPage.getAlertText();

        assertTrue(
                !alertText.toLowerCase().contains("welcome"),
                "Login unexpectedly succeeded"
        );

        authPage.acceptAlert();
    }

    @When("the user clicks the Logout button")
    public void the_user_clicks_the_logout_button() {

        authPage.logout();
    }

    @Then("the user should be logged out")
    public void the_user_should_be_logged_out() {

        assertTrue(
                homePage.isLoginDisplayed(),
                "Login option is not displayed after logout"
        );
    }
}