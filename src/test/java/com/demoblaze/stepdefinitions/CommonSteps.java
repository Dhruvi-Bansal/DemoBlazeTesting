package com.demoblaze.stepdefinitions;

import com.demoblaze.utils.DriverFactory;

import io.cucumber.java.en.Given;

public class CommonSteps {

    @Given("User is on the DemoBlaze home page")
    public void user_is_on_the_demo_blaze_home_page() {

        DriverFactory.getDriver().get(
                "https://www.demoblaze.com/index.html"
        );
    }
}