package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Order form
    private By orderModal = By.id("orderModal");

    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By cardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");

    private By purchaseButton = By.xpath(
            "//button[contains(text(),'Purchase')]");

    // Confirmation
    private By confirmationMessage = By.xpath(
            "//div[contains(@class,'sweet-alert')]//h2");

    public OrderPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isOrderModalDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(orderModal))
                .isDisplayed();
    }

    public void enterName(String name) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                nameField)).sendKeys(name);
    }

    public void enterCountry(String country) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                countryField)).sendKeys(country);
    }

    public void enterCity(String city) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                cityField)).sendKeys(city);
    }

    public void enterCreditCard(String card) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                cardField)).sendKeys(card);
    }

    public void enterMonth(String month) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                monthField)).sendKeys(month);
    }

    public void enterYear(String year) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                yearField)).sendKeys(year);
    }

    public void clickPurchase() {

        wait.until(ExpectedConditions.elementToBeClickable(
                purchaseButton)).click();
    }

    public boolean isPurchaseSuccessful() {

        try {

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    confirmationMessage));

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    public boolean areOrderFieldsDisplayed() {

        return driver.findElement(nameField).isDisplayed()
                && driver.findElement(countryField).isDisplayed()
                && driver.findElement(cityField).isDisplayed()
                && driver.findElement(cardField).isDisplayed()
                && driver.findElement(monthField).isDisplayed()
                && driver.findElement(yearField).isDisplayed();
    }
}