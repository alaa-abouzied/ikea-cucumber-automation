package com.ikea.stepDefs;

import com.ikea.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ShoppingCartStepDefs {
    HomePage homePage = new HomePage();
    ProductDetailsPage productPage = new ProductDetailsPage();

    @When("I navigate to the Lighting category")
    public void go_to_lighting() {
        homePage.clickLightingCategory();
    }

    @When("I go to Lamps")
    public void go_to_lamps() {
        homePage.clickOnLamps();
    }

    @When("I add a random product to the bag")
    public void add_random_product_to_bag() {
        homePage.addToCartOnRandomLampa();
    }

    @When("I open the product details and add it again")
    public void add_same_product_again() {
        productPage.clickAddToBag();
    }

    @Then("the quantity in the cart should be 2")
    public void cart_quantity_should_be_2() {

        String actualNum=productPage.getQuantityNum();
        Assert.assertEquals(actualNum, "2");
    }
}
