package com.demoblaze.stepdefinitions;

import static org.testng.Assert.assertTrue;

import com.demoblaze.pages.AuthPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.utils.DriverFactory;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistrationSteps {

    private HomePage homePage;
    private AuthPage authPage;

    private void initializePages() {

        homePage = new HomePage(DriverFactory.getDriver());
        authPage = new AuthPage(DriverFactory.getDriver());
    }

    @When("the user opens the Sign Up modal")
    public void the_user_opens_the_sign_up_modal() {

        initializePages();

        homePage.clickSignUp();
    }

    @When("the user enters a unique username")
    public void the_user_enters_a_unique_username() {

        String username =
                "testuser" + System.currentTimeMillis();

        authPage.enterSignUpUsername(username);
    }

    @When("the user enters the username {string}")
    public void the_user_enters_the_username(String username) {

        authPage.enterSignUpUsername(username);
    }

    @When("the user enters the password {string}")
    public void the_user_enters_the_password(String password) {

        authPage.enterSignUpPassword(password);
    }

    @When("the user clicks the Sign Up button")
    public void the_user_clicks_the_sign_up_button() {

        authPage.clickSignUp();
    }

    @Then("the registration should be successful")
    public void the_registration_should_be_successful() {

        String alertText = authPage.getAlertText();

        assertTrue(
                alertText.toLowerCase().contains("successful"),
                "Registration was not successful. Alert: "
                        + alertText
        );

        authPage.acceptAlert();
    }

    @Then("the registration should fail")
    public void the_registration_should_fail() {

        String alertText = authPage.getAlertText();

        assertTrue(
                !alertText.toLowerCase().contains("successful"),
                "Registration unexpectedly succeeded"
        );

        authPage.acceptAlert();
    }
}