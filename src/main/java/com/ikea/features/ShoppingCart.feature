Feature: Add Products to Cart

  Scenario: Verify that a product can be added to the shopping cart
    Given I am on the IKEA homepage
    When I navigate to the Lighting category
    And I go to Lamps
    And I add a random product to the bag
    And I open the product details and add it again
    Then the quantity in the cart should be 2
