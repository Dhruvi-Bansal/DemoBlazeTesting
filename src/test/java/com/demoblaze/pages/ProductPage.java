package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;


    // ============================================================
    // EXISTING ADD TO CART
    // ============================================================

    private By addToCartButton =
            By.xpath("//a[contains(text(),'Add to cart')]");


    // ============================================================
    // TC04 - CATEGORY
    // ============================================================

    private By laptopsCategory =
            By.linkText("Laptops");


    // ============================================================
    // TC04 - PRODUCT DETAILS
    // ============================================================

    private By productName =
            By.cssSelector("#tbodyid h2.name");

    private By productPrice =
            By.cssSelector("#tbodyid h3.price-container");

    private By productImage =
            By.cssSelector("#imgp img");

    private By productDescription =
            By.cssSelector("#more-information p");


    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public ProductPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }


    // ============================================================
    // TC04 - CLICK LAPTOPS
    // ============================================================

    public void clickLaptopsCategory() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        laptopsCategory
                )
        ).click();
    }


    // ============================================================
    // TC04 - VERIFY LAPTOP PRODUCTS
    // ============================================================

    public boolean isLaptopProductsDisplayed() {

        By macBookAir =
                By.linkText("MacBook air");

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        macBookAir
                )
        ).isDisplayed();
    }


    // ============================================================
    // TC04 - CLICK MACBOOK AIR
    // ============================================================

    public void clickMacBookAir() {

        By macBookAir =
                By.linkText("MacBook air");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        macBookAir
                )
        ).click();
    }


    // ============================================================
    // TC04 - PRODUCT DETAILS
    // ============================================================

    public boolean isProductDetailsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        productName
                )
        ).isDisplayed();
    }


    public String getProductName() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        productName
                )
        ).getText();
    }


    public boolean isProductPriceDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        productPrice
                )
        ).isDisplayed();
    }


    public boolean isProductImageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        productImage
                )
        ).isDisplayed();
    }


    public boolean isProductDescriptionDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        productDescription
                )
        ).isDisplayed();
    }


    // ============================================================
    // EXISTING - SELECT PRODUCT
    // ============================================================

    public void selectProduct(String productName) {

        By product = By.xpath(
                "//a[contains(@class,'hrefch') and normalize-space()='"
                + productName + "']"
        );

        for (int i = 0; i < 3; i++) {

            try {

                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                product
                        )
                ).click();

                break;

            } catch (
                    org.openqa.selenium.StaleElementReferenceException e
            ) {

                if (i == 2) {
                    throw e;
                }
            }
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        addToCartButton
                )
        );
    }


    // ============================================================
    // EXISTING - ADD TO CART
    // ============================================================

    public void addToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        addToCartButton
                )
        ).click();
    }


    // ============================================================
    // EXISTING - GO BACK HOME
    // ============================================================

    public void goBackToHome() {

        driver.findElement(By.xpath("//a[contains(text(),'Home')]")).click();

        wait.until(ExpectedConditions.urlContains("index.html"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Phones")
        ));
    }
}