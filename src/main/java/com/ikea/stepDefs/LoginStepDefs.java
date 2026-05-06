package com.ikea.stepDefs;

import com.ikea.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginStepDefs {
    HomePage homePage = new HomePage();
    LoginPage loginPage = new LoginPage();


    @When("I click on the \"Login\" button")
    public void i_click_login() {
        homePage.clickOnProfileAndRegister();
    }

    @When("I enter valid email and password")
    public void i_enter_email_password() {
        loginPage.enterEmail("alaatest555@test.com");
        loginPage.enterPassword("Test1234!");
    }

    @When("I click on the \"Login\" button to submit")
    public void i_click_login_submit() {
        loginPage.clickLogin();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in() {
        loginPage.assertSuccessfulLogin();
    }
}

