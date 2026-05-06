package com.ikea.pages;

import com.ikea.factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductDetailsPage {
    private WebDriver driver = DriverFactory.getDriver();

    private By productTitle = By.cssSelector("div[class=\"pip-price-module__information\"] h1");
    private By addToBagButton = By.xpath("//button[@aria-label=\"Add to bag\"][1]");

    public String getProductTitle() {
        String prodTitle = driver.findElement(productTitle).getText();
       // System.out.println("title: " + prodTitle);
        return prodTitle;
    }

    public boolean isMatchingProductTitle(String outerTitle, String innerTitle) {
        String[] outerLines = outerTitle.trim().split("\\r?\\n");
        String[] innerLines = innerTitle.trim().split("\\r?\\n");
        if (outerLines.length < 2 || innerLines.length < 2) {
            return false;
        }

        String outerMainRaw = (outerLines[0] + " " + outerLines[1]).toLowerCase().trim();
        String innerMainRaw = (innerLines[0] + " " + innerLines[1]).toLowerCase().trim();


        String outerMain = outerMainRaw.split(",")[0].trim();
        String innerMain = innerMainRaw.split(",")[0].trim();

        System.out.println("✅ outerMain: " + outerMain);
        System.out.println("✅ innerMain: " + innerMain);

        return outerMain.equals(innerMain);
    }



    public void clickAddToBag() {
        WebElement button = driver.findElement(addToBagButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        button.click();
    }

    public String getQuantityNum(){
        WebElement quantityElement = driver.findElement(By.cssSelector("span.hnf-header__cart-counter"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", quantityElement);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        String quantityText = quantityElement.getText().trim();

        System.out.println("🛒 Items in cart: " + quantityText);

        return  quantityText;

    }

}