package com.ikea.pages;

import com.ikea.factory.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver = DriverFactory.getDriver();


    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By email = By.id("email");
    private By password = By.id("password");
    private By conditionCheck=By.id("privacy-policy-checkbox");
    private By registerButton = By.cssSelector("button[type='submit']");




    public void enterFirstName(String fName) {
        driver.findElement(firstName).sendKeys(fName);
    }

    public void enterLastName(String lName) {
        driver.findElement(lastName).sendKeys(lName);
    }

    public void enterEmail(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickOnTerms(){
        WebElement checkbox = driver.findElement(conditionCheck);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", checkbox);

    }

By createAccountButton = By.cssSelector("button[data-testid='sign-up-create-account']");

    public void scrollToCreateAccountButton() {
        WebElement lastElement = driver.findElement(createAccountButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", lastElement);
        System.out.println("✅ Scrolled to Create Account button.");
        lastElement.click();
    }


    public void clickRegister() {

        WebElement checkbox = driver.findElement(conditionCheck);
        if (!checkbox.isSelected()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
        }

        WebElement register = driver.findElement(registerButton);

        scrollToCreateAccountButton();

    }

    By greetingMessage = By.xpath("//span[@class='hnf-btn__label' and contains(text(),'Hej')]");

    public void assertSuccessfulRegistration() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement hejMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(greetingMessage));

        Assert.assertTrue(hejMessage.isDisplayed(), "Greeting message not displayed. Registration might have failed.");
        System.out.println("Greeting message found: ");
    }


}