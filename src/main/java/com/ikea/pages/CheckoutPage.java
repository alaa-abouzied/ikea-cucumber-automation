package com.ikea.pages;
//
import com.ikea.factory.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.testng.Assert.assertTrue;

public class CheckoutPage {
    private WebDriver driver = DriverFactory.getDriver();

    private By fullNameField = By.cssSelector("input[placeholder=\"Full Name\"]");
    private By governmentField = By.cssSelector("select[id=\"NewAddress_AreaId\"]");
    private By areaField = By.cssSelector("select[id=\"NewAddress_CityAreaId\"]");
    private By emailField = By.cssSelector("input[placeholder=\"sample1@sample.com\"]");
    private By phoneField = By.cssSelector("input[placeholder=\"XXXXXXXXXXX\"]");
    private By addressField = By.cssSelector("input[placeholder=\"Address\"]");
    private By continueBtn = By.cssSelector("button[id=\"billingSubmitButton\"]");
    private By deliveryDate = By.xpath("(//td //a)[2]");
    private By nextBtn = By.cssSelector("button[id=\"deliveryAndAssemblyContinue\"]");

    public void enterBillingAddressInfo(String fullName, String government, String area, String email, String phone, String address) {
        driver.findElement(fullNameField).sendKeys(fullName);
        driver.findElement(governmentField).sendKeys(government);
        driver.findElement(areaField).sendKeys(area);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(continueBtn).click();

    }

    public void selectDeliveryDateAndTime() {
        driver.findElement(deliveryDate).click();
        driver.findElement(nextBtn).click();
    }

//    public void choosePaymentMethod() {
////        driver.findElement(paymentMethod).click();
////        driver.findElement(walletNumField).sendKeys(walletNum);
//        driver.findElement(payButton).click();
//
//    }

public void fillCardData(String cardNum, String holder, String month, String year, String cvv) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    JavascriptExecutor js = (JavascriptExecutor) driver;

    // Switch to the iframe containing card inputs
    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe[src*='paymob']")));

    WebElement cardNumEl = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[placeholder='Card Number']")));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", cardNumEl);
    cardNumEl.sendKeys(cardNum);

    WebElement holderEl = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[placeholder='Card Holder Name']")));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", holderEl);
    holderEl.sendKeys(holder);

    WebElement monthEl = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[paymob_field='card_expiry_mm']")));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", monthEl);
    monthEl.sendKeys(month);

    WebElement yearEl = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[paymob_field='card_expiry_yy']")));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", yearEl);
    yearEl.sendKeys(year);

    WebElement cvvEl = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[paymob_field='card_cvn']")));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", cvvEl);
    cvvEl.sendKeys(cvv);

    WebElement payBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//form //input[@value='Pay'])[1]")));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", payBtn);
    payBtn.click();

    // Switch back to default content
    driver.switchTo().defaultContent();
}



    public boolean isOTPMessageDisplayed() {
//        return driver.findElement(otpMessage).isDisplayed();
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("✅ Alert appeared with text: " + alert.getText());
            alert.accept(); // Optional: accept/dismiss based on behavior
            return true;
        } catch (TimeoutException e) {
            System.out.println("❌ Alert did not appear.");
            return false;
        }
    }
    public void assertPaymentFailureDisplayed() {
        WebElement errorEl = driver.findElement(By.cssSelector("div.finaltitle.canceled"));
        String actualText = errorEl.getText().toLowerCase();
        System.out.println("❗ Payment Result Text: " + actualText);

        assertTrue(actualText.contains("payment failure"), "❌ Payment failure message not found!");
    }


}
