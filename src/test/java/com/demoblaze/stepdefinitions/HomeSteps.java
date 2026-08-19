package com.demoblaze.stepdefinitions;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;

import com.demoblaze.pages.HomePage;
import com.demoblaze.utils.DriverFactory;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomeSteps {

    private HomePage homePage;

    private void initializePage() {
        homePage = new HomePage(DriverFactory.getDriver());
    }

    @Then("the Home link should be displayed")
    public void the_home_link_should_be_displayed() {

        initializePage();

        assertTrue(
                homePage.isHomeDisplayed(),
                "Home link is not displayed"
        );
    }

    @Then("the Cart link should be displayed")
    public void the_cart_link_should_be_displayed() {

        assertTrue(
                homePage.isCartDisplayed(),
                "Cart link is not displayed"
        );
    }

    @Then("the Login link should be displayed")
    public void the_login_link_should_be_displayed() {

        assertTrue(
                homePage.isLoginDisplayed(),
                "Login link is not displayed"
        );
    }

    @Then("the Sign Up link should be displayed")
    public void the_sign_up_link_should_be_displayed() {

        assertTrue(
                homePage.isSignUpDisplayed(),
                "Sign Up link is not displayed"
        );
    }

    @When("the user clicks the Cart link")
    public void the_user_clicks_the_cart_link() {

        initializePage();
        homePage.clickCart();
    }

    @When("the user clicks the Home link")
    public void the_user_clicks_the_home_link() {

        homePage.clickHome();
    }

    @Then("the Cart page should be displayed")
    public void the_cart_page_should_be_displayed() {

        assertTrue(
                DriverFactory.getDriver()
                        .getCurrentUrl()
                        .contains("cart.html"),
                "Cart page was not opened"
        );
    }

    @Then("the Home page should be displayed")
    public void the_home_page_should_be_displayed() {

        assertTrue(
                DriverFactory.getDriver()
                        .getCurrentUrl()
                        .contains("index.html"),
                "Home page was not opened"
        );
    }

    @Then("the Phones category should be displayed")
    public void the_phones_category_should_be_displayed() {

        assertTrue(
                DriverFactory.getDriver()
                        .findElement(By.linkText("Phones"))
                        .isDisplayed(),
                "Phones category is not displayed"
        );
    }

    @Then("the Laptops category should be displayed")
    public void the_laptops_category_should_be_displayed() {

        assertTrue(
                DriverFactory.getDriver()
                        .findElement(By.linkText("Laptops"))
                        .isDisplayed(),
                "Laptops category is not displayed"
        );
    }

    @Then("the Monitors category should be displayed")
    public void the_monitors_category_should_be_displayed() {

        assertTrue(
                DriverFactory.getDriver()
                        .findElement(By.linkText("Monitors"))
                        .isDisplayed(),
                "Monitors category is not displayed"
        );
    }
}