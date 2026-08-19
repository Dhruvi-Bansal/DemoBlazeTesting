package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By addToCartButton =
            By.xpath("//a[contains(text(),'Add to cart')]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectProduct(String productName) {

        By product = By.xpath(
                "//a[contains(@class,'hrefch') and normalize-space()='"
                + productName + "']");

        for (int i = 0; i < 3; i++) {

            try {

                wait.until(
                        ExpectedConditions.elementToBeClickable(product)
                ).click();

                break;

            } catch (org.openqa.selenium.StaleElementReferenceException e) {

                if (i == 2) {
                    throw e;
                }
            }
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        addToCartButton)
        );
    }

    public void addToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        addToCartButton)
        ).click();
    }

    public void goBackToHome() {

        driver.get("https://www.demoblaze.com/index.html");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.linkText("Phones"))
        );
    }
}