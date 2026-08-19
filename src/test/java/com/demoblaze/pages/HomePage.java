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
    
    private By homeLink = By.xpath("//a[contains(text(),'Home')]");
    private By loginLink = By.id("login2");
    private By signUpLink = By.id("signin2");

    // Cart
    private By cartLink = By.id("cartur");
    
    public void clickHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeLink)).click();
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public void clickSignUp() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpLink)).click();
    }
    
    public boolean isHomeDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(homeLink)
        ).isDisplayed();
    }

    public boolean isCartDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartLink)
        ).isDisplayed();
    }

    public boolean isLoginDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginLink)
        ).isDisplayed();
    }

    public boolean isSignUpDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(signUpLink)
        ).isDisplayed();
    }
    
    public boolean isPhonesCategoryDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(phonesCategory)
        ).isDisplayed();
    }

    public boolean isLaptopsCategoryDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(laptopsCategory)
        ).isDisplayed();
    }

    public boolean isMonitorsCategoryDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(monitorsCategory)
        ).isDisplayed();
    }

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

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("tbodyid")
        ));
    }
}