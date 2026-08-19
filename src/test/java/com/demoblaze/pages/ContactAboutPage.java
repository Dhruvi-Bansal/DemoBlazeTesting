package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactAboutPage {

    private WebDriver driver;
    private WebDriverWait wait;


    // ============================================================
    // CONTACT US
    // ============================================================

    private By contactLink =
            By.linkText("Contact");

    private By contactModal =
            By.id("exampleModal");

    private By contactEmail =
            By.id("recipient-email");

    private By contactName =
            By.id("recipient-name");

    private By contactMessage =
            By.id("message-text");

    private By sendMessageButton =
            By.xpath(
                    "//div[@id='exampleModal']//button[contains(text(),'Send message')]"
            );


    // ============================================================
    // ABOUT US
    // ============================================================

    private By aboutUsLink =
            By.linkText("About us");

    private By aboutUsModal =
            By.id("videoModal");

    private By aboutUsInformation =
            By.xpath(
                    "//div[@id='videoModal']//div[contains(@class,'modal-body')]"
            );

    private By aboutUsCloseButton =
            By.xpath(
                    "//div[@id='videoModal']//button[contains(text(),'Close')]"
            );


    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public ContactAboutPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }


    // ============================================================
    // CONTACT - OPEN
    // ============================================================

    public void clickContact() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        contactLink
                )
        ).click();
    }


    public boolean isContactModalDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        contactModal
                )
        ).isDisplayed();
    }


    // ============================================================
    // CONTACT - ENTER EMAIL
    // ============================================================

    public void enterContactEmail(String email) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        contactEmail
                )
        ).sendKeys(email);
    }


    // ============================================================
    // CONTACT - ENTER NAME
    // ============================================================

    public void enterContactName(String name) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        contactName
                )
        ).sendKeys(name);
    }


    // ============================================================
    // CONTACT - ENTER MESSAGE
    // ============================================================

    public void enterMessage(String message) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        contactMessage
                )
        ).sendKeys(message);
    }


    // ============================================================
    // CONTACT - SEND
    // ============================================================

    public void clickSendMessage() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        sendMessageButton
                )
        ).click();
    }


    // ============================================================
    // ABOUT US - OPEN
    // ============================================================

    public void clickAboutUs() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        aboutUsLink
                )
        ).click();
    }


    public boolean isAboutUsModalDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        aboutUsModal
                )
        ).isDisplayed();
    }


    // ============================================================
    // ABOUT US - INFORMATION
    // ============================================================

    public boolean isAboutUsInformationDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        aboutUsInformation
                )
        ).isDisplayed();
    }


    // ============================================================
    // ABOUT US - CLOSE
    // ============================================================

    public void closeAboutUs() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        aboutUsCloseButton
                )
        ).click();
    }


    public boolean isAboutUsModalClosed() {

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        aboutUsModal
                )
        );
    }
}