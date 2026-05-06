
package com.ikea.pages;

import com.ikea.factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver = DriverFactory.getDriver();


    private By emailField = By.id("login-email");
    private By passwordField = By.id("login-password");
    private By loginButton = By.xpath("//button[@data-testid='login']");

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    By greetingMessage = By.xpath("//span[@class='hnf-btn__label' and contains(text(),'Hej')]");

    public void assertSuccessfulLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement hejMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(greetingMessage));

        Assert.assertTrue(hejMessage.isDisplayed(), "Greeting message not displayed. Login might have failed.");
        System.out.println("Greeting message found: ");
    }
}