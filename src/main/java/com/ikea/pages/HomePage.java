package com.ikea.pages;

import com.ikea.factory.DriverFactory;
import org.openqa.selenium.*;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class HomePage {
    private WebDriver driver = DriverFactory.getDriver();
    private By profileIcon = By.xpath("//div[@class=\"hnf-header hnf-header--store hnf-header--nextnav\"]//div[@aria-label=\"shopping-links\"]//div[@id=\"hnf-header-profile\"]");
    private By createAccBtn= By.xpath("//button[@data-testid=\"create-account\"]");
    private By searchBox = By.id("ikea-search-input");
    private By searchIcon = By.xpath("//form[@class=\"search-box-form\"]//button[@type=\"submit\"]");
    private By lightingCategory=By.xpath("(//div[@class=\"hnf-tabs-navigation__card__imagebox\"])[12]");
    private By lamps=By.xpath("(//ul[@class=\"hnf-dropdown__column\"]//a)[1]");


    public void clickOnProfileAndRegister(){
        driver.findElement(profileIcon).click();
    }

    public void clickOnCreateAcc(){
        driver.findElement(createAccBtn).click();
    }

    public void searchFor(String keyword) {
        driver.findElement(searchBox).sendKeys(keyword);
    }
    public void clickOnSearchIcon(){
        driver.findElement(searchIcon).click();
    }

    public boolean areSearchResultsRelevant(String keyword) {
        List<WebElement> results = driver.findElements(By.cssSelector("span[data-testid='product-compact-title']"));
        for (WebElement result : results) {
            if (!result.getText().toLowerCase().contains(keyword.toLowerCase())) {
                return false;
            }
        }
        return true;
    }

    public void dismissCookieBannerIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement acceptBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
            acceptBtn.click();
            System.out.println("Cookie banner dismissed.");
        } catch (Exception e) {
            System.out.println("No cookie banner found.");
        }
    }
    public String clickRandomProductByName() {

        dismissCookieBannerIfPresent();;
        List<WebElement> products = driver.findElements(
                By.cssSelector("div[class=\"alfuttaim-product-shelf-carousel-slide\"]")
        );

        if (products.isEmpty()) {
            throw new RuntimeException("No products found.");
        }

        WebElement randomProduct = products.get(new Random().nextInt(products.size()));
         String outerTitle= randomProduct.getText();
        System.out.println("outerTitle::: "+outerTitle);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", randomProduct);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(randomProduct))
                .click();
        return outerTitle;
    }

    public void clickLightingCategory() {
        driver.findElement(lightingCategory).click();
    }

    public void clickOnLamps(){
        driver.findElement(lamps).click();
    }

    public void addToCartOnRandomLampa() {
        dismissCookieBannerIfPresent();

        List<WebElement> lampas = driver.findElements(By.cssSelector("div.plp-fragment-wrapper"));

        if (lampas.isEmpty()) {
            throw new RuntimeException("No products found on the page.");
        }
        int randomIndex = new Random().nextInt(lampas.size());
        WebElement randomLampa = lampas.get(randomIndex);

        try {
            // Scroll into view in case it's not visible
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", randomLampa);
            Thread.sleep(500);

            WebElement addToCartBtn = randomLampa.findElement(
                    By.cssSelector("button[aria-label^='Add']")
            );
            addToCartBtn.click();
            System.out.println("Add to Cart clicked for product at index: " + randomIndex);

            Thread.sleep(1000);
            randomLampa.click();
            System.out.println("Product div clicked.");

        } catch (NoSuchElementException e) {
            throw new RuntimeException("Add to Cart button not found in the selected product.");
        } catch (ElementClickInterceptedException e) {
            throw new RuntimeException("Element click was intercepted.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted during wait.");
        }
    }


    public void addToFavorites(){
        dismissCookieBannerIfPresent();

        List<WebElement> favs = driver.findElements(By.xpath("//div[@class='pip-product-compact__buttons-container']//button[contains(@aria-label, 'Save to shopping list')]"));

        if (favs.isEmpty()) {
            throw new RuntimeException("No products found on the page.");
        }
        // Choose a random product
        WebElement randomFav = favs.get(new Random().nextInt(favs.size()));
         ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", randomFav);
            new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(randomFav))
                .click();
            System.out.println("Favorite icon clicked.");
        }

    public void clickViewButtonInFavoriteModal() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Thread.sleep(100);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.hnf-toast.hnf-toast--show[role='alertdialog']")
        ));

        WebElement viewButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='hnf-toast__action']//button[.//span[text()='View']]")
        ));
        viewButton.click();
    }

    public void addRandomProductToCart() {
        dismissCookieBannerIfPresent();

        List<WebElement> carts = driver.findElements(By.xpath("//div[@class='pip-product-compact__buttons-container']//button[contains(@aria-label,'Add to bag')]"));

        if (carts.isEmpty()) {
            throw new RuntimeException("No products found on the page.");
        }
        // Choose a random product
        WebElement randomCart = carts.get(new Random().nextInt(carts.size()));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", randomCart);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(randomCart))
                .click();
        System.out.println("Cart icon clicked.");

    }
    public void clickGoToBagButtonInFavoriteModal() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Thread.sleep(100);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.hnf-toast.hnf-toast--show[role='alertdialog']")
        ));

        WebElement goToBagButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='hnf-toast__action']//button[.//span[text()='Go to bag']]")
        ));
        goToBagButton.click();

        WebElement checkoutButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-testid=\"summary-checkout-button\"]")
        ));
        checkoutButton.click();
    }

}
