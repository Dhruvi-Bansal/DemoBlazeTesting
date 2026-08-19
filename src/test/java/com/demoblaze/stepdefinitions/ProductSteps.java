package com.demoblaze.stepdefinitions;

import org.testng.Assert;

import com.demoblaze.pages.ProductPage;
import com.demoblaze.utils.DriverFactory;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductSteps {

    private ProductPage productPage;


    // ============================================================
    // TC04 - CATEGORY
    // ============================================================

    @When("User clicks on the {string} category")
    public void user_clicks_on_the_category(String category) {

        productPage = new ProductPage(
                DriverFactory.getDriver()
        );

        if (category.equalsIgnoreCase("Laptops")) {

            productPage.clickLaptopsCategory();

        } else {

            Assert.fail(
                    "Unsupported category: " + category
            );
        }
    }


    @Then("Laptop products should be displayed")
    public void laptop_products_should_be_displayed() {

        Assert.assertTrue(
                productPage.isLaptopProductsDisplayed(),
                "Laptop products are not displayed"
        );
    }


    // ============================================================
    // TC04 - PRODUCT
    // ============================================================

    @When("User clicks on the {string} product")
    public void user_clicks_on_the_product(String product) {

        if (product.equalsIgnoreCase("MacBook air")) {

            productPage.clickMacBookAir();

        } else {

            Assert.fail(
                    "Unsupported product: " + product
            );
        }
    }


    @Then("Product details page should be displayed")
    public void product_details_page_should_be_displayed() {

        Assert.assertTrue(
                productPage.isProductDetailsDisplayed(),
                "Product details page is not displayed"
        );
    }


    @And("Product name should be {string}")
    public void product_name_should_be(String expectedName) {

        String actualName =
                productPage.getProductName();

        Assert.assertEquals(
                actualName,
                expectedName,
                "Product name does not match"
        );
    }


    @And("Product price should be displayed")
    public void product_price_should_be_displayed() {

        Assert.assertTrue(
                productPage.isProductPriceDisplayed(),
                "Product price is not displayed"
        );
    }


    @And("Product image should be displayed")
    public void product_image_should_be_displayed() {

        Assert.assertTrue(
                productPage.isProductImageDisplayed(),
                "Product image is not displayed"
        );
    }


    @And("Product description should be displayed")
    public void product_description_should_be_displayed() {

        Assert.assertTrue(
                productPage.isProductDescriptionDisplayed(),
                "Product description is not displayed"
        );
    }
}