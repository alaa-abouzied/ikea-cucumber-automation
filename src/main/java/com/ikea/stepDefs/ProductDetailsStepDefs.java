package com.ikea.stepDefs;

import com.ikea.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ProductDetailsStepDefs {
    HomePage homePage = new HomePage();
    ProductDetailsPage detailsPage = new ProductDetailsPage();
    String productTitle= homePage.clickRandomProductByName();
    String productDetailsTitle=detailsPage.getProductTitle();
    String expectedTitle;

    @When("I click on a random product")
    public void i_click_random_product() {
       // System.out.println("title1"+productTitle);
    }

    @Then("I should be taken to the product details page")
    public void i_should_see_details_page() {
        Assert.assertNotNull(productDetailsTitle);
    }

    @Then("the product information should match what was shown on the homepage")
    public void product_info_should_match() {

       Boolean result= detailsPage.isMatchingProductTitle(productTitle,productDetailsTitle);
        System.out.println("result:"+ result);
        Assert.assertTrue(result);
    }
}
