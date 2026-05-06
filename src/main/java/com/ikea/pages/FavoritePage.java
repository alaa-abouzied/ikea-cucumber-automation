package com.ikea.pages;
//
import com.ikea.factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FavoritePage {
    private WebDriver driver = DriverFactory.getDriver();

    private By favoriteProduct = By.cssSelector("div[data-testid=\"list-page-buy-online-tab-panel\"]");
    private By moreActionBtn=By.cssSelector("article[data-testid=\"list-product\"] section[class=\"_flex1_1e3w0_134 \"] button[aria-haspopup=\"dialog\"]");
    private By removeItemButton = By.xpath("(//ul[@id=\"listview\"] //li)[2]");
    private By confirmRemoveBtn = By.xpath("(//div[@id=\"confirmation-prompt-modal\"] //button)[1]");


    public boolean isFavoriteDisplayed() {
        return driver.findElements(favoriteProduct).size() > 0;
    }
//
    public void removeFromFavorites() {
        driver.findElement(moreActionBtn).click();
        driver.findElement(removeItemButton).click();
        driver.findElement(confirmRemoveBtn).click();
    }
}