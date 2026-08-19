package com.demoblaze.stepdefinitions;

import org.openqa.selenium.Alert;
import org.testng.Assert;

import com.demoblaze.pages.ContactAboutPage;
import com.demoblaze.utils.DriverFactory;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ContactAboutSteps {

    private ContactAboutPage contactAboutPage;


    // ============================================================
    // CONTACT US
    // ============================================================

    @When("User opens the Contact Us modal")
    public void user_opens_the_contact_us_modal() {

        contactAboutPage =
                new ContactAboutPage(
                        DriverFactory.getDriver()
                );

        contactAboutPage.clickContact();
    }


    @Then("Contact Us modal should be displayed")
    public void contact_us_modal_should_be_displayed() {

        Assert.assertTrue(
                contactAboutPage.isContactModalDisplayed(),
                "Contact Us modal is not displayed"
        );
    }


    @When("User enters contact email {string}")
    public void user_enters_contact_email(String email) {

        contactAboutPage.enterContactEmail(email);
    }


    @And("User enters contact name {string}")
    public void user_enters_contact_name(String name) {

        contactAboutPage.enterContactName(name);
    }


    @And("User enters message {string}")
    public void user_enters_message(String message) {

        contactAboutPage.enterMessage(message);
    }


    @And("User sends the contact message")
    public void user_sends_the_contact_message() {

        contactAboutPage.clickSendMessage();
    }


    @Then("Contact message should be sent successfully")
    public void contact_message_should_be_sent_successfully() {

        Alert alert =
                DriverFactory.getDriver()
                        .switchTo()
                        .alert();

        String alertText =
                alert.getText();

        Assert.assertTrue(
                alertText.toLowerCase().contains("thanks"),
                "Contact success message is not displayed"
        );

        alert.accept();
    }


    // ============================================================
    // ABOUT US
    // ============================================================

    @When("User opens the About Us modal")
    public void user_opens_the_about_us_modal() {

        contactAboutPage =
                new ContactAboutPage(
                        DriverFactory.getDriver()
                );

        contactAboutPage.clickAboutUs();
    }


    @Then("About Us modal should be displayed")
    public void about_us_modal_should_be_displayed() {

        Assert.assertTrue(
                contactAboutPage.isAboutUsModalDisplayed(),
                "About Us modal is not displayed"
        );
    }


    @And("About Us information should be displayed")
    public void about_us_information_should_be_displayed() {

        Assert.assertTrue(
                contactAboutPage.isAboutUsInformationDisplayed(),
                "About Us information is not displayed"
        );
    }


    @When("User closes the About Us modal")
    public void user_closes_the_about_us_modal() {

        contactAboutPage.closeAboutUs();
    }


    @Then("About Us modal should be closed")
    public void about_us_modal_should_be_closed() {

        Assert.assertTrue(
                contactAboutPage.isAboutUsModalClosed(),
                "About Us modal is still displayed"
        );
    }
}