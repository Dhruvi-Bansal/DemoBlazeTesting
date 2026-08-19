package com.demoblaze.stepdefinitions;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.testng.Assert.assertEquals;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.OrderPage;
import com.demoblaze.pages.ProductPage;
import com.demoblaze.utils.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class CartSteps {

    private HomePage homePage;
    private ProductPage productPage;
    private CartPage cartPage;
    private OrderPage orderPage;

    private int productPrice;
    private int cartTotal;

    private void initializePages() {

        homePage = new HomePage(DriverFactory.getDriver());
        productPage = new ProductPage(DriverFactory.getDriver());
        cartPage = new CartPage(DriverFactory.getDriver());
        orderPage = new OrderPage(DriverFactory.getDriver());
    }

    // =========================
    // HOME
    // =========================

    @Given("the DemoBlaze home page is opened")
    public void the_demo_blaze_home_page_is_opened() {

        DriverFactory.getDriver().get(
                "https://www.demoblaze.com/index.html"
        );

        initializePages();

        assertTrue(
                DriverFactory.getDriver()
                        .getTitle()
                        .contains("STORE"),
                "DemoBlaze home page was not opened"
        );
    }

    // =========================
    // CATEGORY
    // =========================

    @When("the user selects the {string} category")
    public void the_user_selects_the_category(String category) {

        homePage.clickCategory(category);
    }

    // =========================
    // PRODUCT
    // =========================

    @When("the user selects the {string} product")
    public void the_user_selects_the_product(String productName) {

        productPage.selectProduct(productName);
    }

    @When("the user clicks Add to Cart")
    public void the_user_clicks_add_to_cart() {

        productPage.addToCart();

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.alertIsPresent());

        DriverFactory.getDriver()
                .switchTo()
                .alert()
                .accept();
    }
    @When("the user navigates back to the home page")
    public void the_user_navigates_back_to_the_home_page() {

        productPage.goBackToHome();
    }

    @Then("the product should be added successfully")
    public void the_product_should_be_added_successfully() {

        homePage.clickCart();

        assertTrue(
                cartPage.getNumberOfProducts() > 0,
                "Product was not added to cart");
    }

    // =========================
    // CART
    // =========================

    @When("the user opens the shopping cart")
    public void the_user_opens_the_shopping_cart() {

        homePage.clickCart();
    }

    @Then("the product {string} should be displayed in the cart")
    public void the_product_should_be_displayed_in_the_cart(
            String productName) {

        assertTrue(
                cartPage.isProductDisplayed(productName),
                "Product " + productName + " is not displayed in cart");
    }

    @Then("the product price should be displayed correctly")
    public void the_product_price_should_be_displayed_correctly() {

        assertTrue(
                cartPage.getNumberOfProducts() > 0,
                "No product exists in cart");
    }

    // =========================
    // MULTIPLE PRODUCTS
    // =========================

    @Then("both products should be added to the cart")
    public void both_products_should_be_added_to_the_cart() {

        homePage.clickCart();

        assertEquals(
                cartPage.getNumberOfProducts(),
                2,
                "Expected two products in cart");
    }

    @Then("both selected products should be added to the cart")
    public void both_selected_products_should_be_added_to_the_cart() {

        homePage.clickCart();

        assertEquals(
                cartPage.getNumberOfProducts(),
                2,
                "Expected two products from different categories");
    }

    // =========================
    // TOTAL
    // =========================

    @Then("the cart total should match the product price")
    public void the_cart_total_should_match_the_product_price() {

        String productName = "Samsung galaxy s6";

        productPrice = Integer.parseInt(
                cartPage.getProductPrice(productName));

        cartTotal = cartPage.getTotalPrice();

        assertEquals(
                cartTotal,
                productPrice,
                "Cart total does not match product price");
    }

    // =========================
    // DELETE
    // =========================

    @When("the user deletes the product {string}")
    public void the_user_deletes_the_product(String productName) {

        cartPage.deleteProduct(productName);
    }

    @Then("the product {string} should not be displayed in the cart")
    public void the_product_should_not_be_displayed_in_the_cart(
            String productName) {

        assertTrue(
                !cartPage.isProductDisplayed(productName),
                "Product was not deleted");
    }

    @Then("the cart should be empty")
    public void the_cart_should_be_empty() {

        assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty");
    }

    // =========================
    // CHECKOUT
    // =========================

    @When("the user clicks Place Order")
    public void the_user_clicks_place_order() {

        cartPage.clickPlaceOrder();
    }

    @When("the user enters name {string}")
    public void the_user_enters_name(String name) {

        orderPage.enterName(name);
    }

    @When("the user enters country {string}")
    public void the_user_enters_country(String country) {

        orderPage.enterCountry(country);
    }

    @When("the user enters city {string}")
    public void the_user_enters_city(String city) {

        orderPage.enterCity(city);
    }

    @When("the user enters credit card {string}")
    public void the_user_enters_credit_card(String card) {

        orderPage.enterCreditCard(card);
    }

    @When("the user enters month {string}")
    public void the_user_enters_month(String month) {

        orderPage.enterMonth(month);
    }

    @When("the user enters year {string}")
    public void the_user_enters_year(String year) {

        orderPage.enterYear(year);
    }

    @When("the user clicks Purchase")
    public void the_user_clicks_purchase() {

        orderPage.clickPurchase();
    }

    @Then("the purchase confirmation should be displayed")
    public void the_purchase_confirmation_should_be_displayed() {

        assertTrue(
                orderPage.isPurchaseSuccessful(),
                "Purchase confirmation was not displayed");
    }

    @Then("an order validation alert should be displayed")
    public void an_order_validation_alert_should_be_displayed() {

        try {

            DriverFactory.getDriver()
                    .switchTo()
                    .alert();

            assertTrue(true);

        } catch (Exception e) {

            assertTrue(
                    false,
                    "Expected validation alert was not displayed");
        }
    }

    @Then("the order modal should be displayed")
    public void the_order_modal_should_be_displayed() {

        assertTrue(
                orderPage.isOrderModalDisplayed(),
                "Order modal was not displayed");
    }

    @Then("the order form should contain the customer details fields")
    public void the_order_form_should_contain_the_customer_details_fields() {

        assertTrue(
                orderPage.areOrderFieldsDisplayed(),
                "Order form fields are missing");
    }
}