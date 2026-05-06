package com.ikea.stepDefs;

import com.ikea.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class SearchStepDefs {
    HomePage homePage = new HomePage();
//    SearchPage searchPage = new SearchPage();

    @When("I enter {string} into the search bar")
    public void i_enter_into_search(String keyword) {
        homePage.searchFor(keyword);
    }

    @When("I click the search icon")
    public void i_click_search_icon() {
        homePage.clickOnSearchIcon();
    }

    @Then("I should see products related to {string}")
    public void i_should_see_products_related_to(String keyword) {
        boolean isDisplayed = homePage.areSearchResultsRelevant(keyword);
        Assert.assertTrue(isDisplayed, "Products are not related to the keyword: " + keyword);
    }

}
