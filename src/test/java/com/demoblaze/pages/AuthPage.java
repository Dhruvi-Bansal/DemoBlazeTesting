package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AuthPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public AuthPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

  

    private By signUpUsername = By.id("sign-username");
    private By signUpPassword = By.id("sign-password");
    private By signUpButton = By.xpath("//button[contains(text(),'Sign up')]");


    private By loginUsername = By.id("loginusername");
    private By loginPassword = By.id("loginpassword");
    private By loginButton = By.xpath("//button[contains(text(),'Log in')]");


    private By logoutLink = By.id("logout2");



    public void enterSignUpUsername(String username) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(signUpUsername)
        ).sendKeys(username);
    }

    public void enterSignUpPassword(String password) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(signUpPassword)
        ).sendKeys(password);
    }

    public void clickSignUp() {

        wait.until(
                ExpectedConditions.elementToBeClickable(signUpButton)
        ).click();
    }




    public void enterLoginUsername(String username) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginUsername)
        ).sendKeys(username);
    }

    public void enterLoginPassword(String password) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginPassword)
        ).sendKeys(password);
    }

    public void clickLogin() {

        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }


    public String getAlertText() {

        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );

        return alert.getText();
    }

    public void acceptAlert() {

        wait.until(
                ExpectedConditions.alertIsPresent()
        ).accept();
    }




    public void logout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(logoutLink)
        ).click();
    }
}