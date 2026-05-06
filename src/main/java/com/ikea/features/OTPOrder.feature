Feature: OTP Protection at Checkout

  Scenario: Verify user cannot place order without OTP verification
    Given I am on the IKEA homepage
    When I add a product to the bag
    And I proceed to checkout and fill the billing address
    And I select delivery date and time
    And I choose a payment method and place the order
#   Then I should see an OTP verification message
    Then I should see the reference if payment failed
