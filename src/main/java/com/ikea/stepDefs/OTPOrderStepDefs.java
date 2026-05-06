package com.ikea.stepDefs;

import com.ikea.pages.*;
import io.cucumber.java.en.*;

public class OTPOrderStepDefs {
    HomePage homePage = new HomePage();
    ProductDetailsPage productPage = new ProductDetailsPage();
    CheckoutPage checkoutPage = new CheckoutPage();

    @When("I add a product to the bag")
    public void iAddAProductToTheBag() throws InterruptedException {
        homePage.addRandomProductToCart();
        homePage.clickGoToBagButtonInFavoriteModal();
    }

    @When("I proceed to checkout and fill the billing address")
    public void fill_checkout_address() {
        checkoutPage.enterBillingAddressInfo("Alaa AbouZied", "Cairo","Maadi","alaa@test.com","01552366987","Testtt");
    }

    @When("I select delivery date and time")
    public void select_delivery_date_time() {
        checkoutPage.selectDeliveryDateAndTime();
    }
//
    @When("I choose a payment method and place the order")
    public void place_order_with_payment() {
//        checkoutPage.choosePaymentMethod();
        checkoutPage.fillCardData("374245455400126","AlaaTest","05","26","1234");
//        checkoutPage.clickPlaceOrder();
    }

//    @Then("I should see an OTP verification message")
//    public void verify_otp_message() {
//        Assert.assertTrue(checkoutPage.isOTPMessageDisplayed(), "Expected alert did not appear. because the payment failed");
//    }

    @Then("I should see the reference if payment failed")
    public void iShouldSeeTheReferenceIfPaymentFailed() {
        checkoutPage.assertPaymentFailureDisplayed();

    }


//
//
}
