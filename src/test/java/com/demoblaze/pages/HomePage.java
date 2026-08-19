package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Categories
    private By phonesCategory = By.linkText("Phones");
    private By laptopsCategory = By.linkText("Laptops");
    private By monitorsCategory = By.linkText("Monitors");

    // Cart
    private By cartLink = By.id("cartur");

    public void clickCategory(String category) {

        By categoryLocator;

        switch (category.toLowerCase()) {

            case "phones":
                categoryLocator = phonesCategory;
                break;

            case "laptops":
                categoryLocator = laptopsCategory;
                break;

            case "monitors":
                categoryLocator = monitorsCategory;
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid category: " + category);
        }

        wait.until(
                ExpectedConditions.elementToBeClickable(categoryLocator)
        ).click();

        wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector("#tbodyid .card")
                )
        );
    }

    public void clickCart() {

        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();

        wait.until(ExpectedConditions.urlContains("cart.html"));
    }
}