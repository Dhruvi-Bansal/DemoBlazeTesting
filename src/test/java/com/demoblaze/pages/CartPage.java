package com.demoblaze.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Cart table
    private By cartRows = By.cssSelector("#tbodyid tr");

    // Total
    private By totalPrice = By.id("totalp");

    // Place order
    private By placeOrderButton = By.xpath(
            "//button[contains(text(),'Place Order')]");

    public CartPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductDisplayed(String productName) {

        By product = By.xpath(
                "//tbody[@id='tbodyid']//td[normalize-space()='"
                + productName + "']");

        try {

            wait.until(ExpectedConditions.visibilityOfElementLocated(product));

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    public String getProductPrice(String productName) {

        By product = By.xpath(
                "//tbody[@id='tbodyid']//tr[td[normalize-space()='"
                + productName + "']]//td[3]");

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(product))
                .getText();
    }

    public int getTotalPrice() {

        String total = wait.until(
                ExpectedConditions.visibilityOfElementLocated(totalPrice))
                .getText();

        return Integer.parseInt(total);
    }

    public int getNumberOfProducts() {

        wait.until(ExpectedConditions.urlContains("cart.html"));

        try {
            wait.until(driver ->
                    driver.findElements(cartRows).size() > 0
            );
        } catch (Exception e) {
        }

        return driver.findElements(cartRows).size();
    }

    public void deleteProduct(String productName) {

        By deleteButton = By.xpath(
                "//tbody[@id='tbodyid']//tr[td[normalize-space()='"
                + productName + "']]//a[text()='Delete']");

        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath(
                "//tbody[@id='tbodyid']//td[normalize-space()='"
                + productName + "']")));
    }

    public boolean isCartEmpty() {

        return driver.findElements(cartRows).isEmpty();
    }

    public void clickPlaceOrder() {

        wait.until(ExpectedConditions.elementToBeClickable(
                placeOrderButton)).click();
    }
}