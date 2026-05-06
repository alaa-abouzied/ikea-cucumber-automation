package com.ikea.stepDefs;
import com.ikea.pages.*;
import io.cucumber.java.en.*;


public class RegisterStepDefs {
    HomePage homePage = new HomePage();
    RegisterPage registerPage = new RegisterPage();



    @Given("I am on the IKEA homepage")
    public void i_am_on_the_ikea_homepage() {
        // Already handled by hooks
    }

    @When("I click on the \"profile\" icon")
    public void iClickOnTheIcon() {
        homePage.clickOnProfileAndRegister();
    }

    @When("I click on the \"Create Account\" link")
    public void i_click_create_account() {
        homePage.clickOnCreateAcc();
    }

    @When("I enter valid registration details")
    public void i_enter_valid_registration_details() {
        registerPage.enterFirstName("Alaa");
        registerPage.enterLastName("AbouZied");
//        registerPage.enterEmail("testuser"+System.currentTimeMillis()+"@gmail.com");
        registerPage.enterEmail("alaatest555@test.com");
        registerPage.enterPassword("Test1234!");
        registerPage.clickOnTerms();
;
    }

    @When("I click on the \"Register\" button")
    public void i_click_register_button() {
        registerPage.clickRegister();
    }


    @Then("I should be registered and redirected to the homepage")
    public void i_should_be_registered_and_redirected_to_the_homepage() {
        new RegisterPage().assertSuccessfulRegistration();
    }



}
