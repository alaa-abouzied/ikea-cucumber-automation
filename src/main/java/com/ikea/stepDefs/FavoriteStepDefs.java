package com.ikea.stepDefs;
//
import com.ikea.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class FavoriteStepDefs {
    HomePage homePage = new HomePage();

    FavoritePage favoritePage = new FavoritePage();


    @When("I add a random product to favorites")
    public void add_to_favorites(){
        homePage.addToFavorites();
    }

    @When("I open the Favorite page")
    public void open_favorite_page() throws InterruptedException {
        homePage.clickViewButtonInFavoriteModal();
    }

    @Then("the product should be listed")
    public void product_should_be_listed() {
        Assert.assertTrue(favoritePage.isFavoriteDisplayed());
    }

    @Then("I remove the product from favorites")
  public void remove_from_favorites() {
        favoritePage.removeFromFavorites();
    }
}