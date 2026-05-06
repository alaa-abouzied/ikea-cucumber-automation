Feature: Product Detail Navigation

  Scenario: Verify that clicking on a product opens the product details page
    Given I am on the IKEA homepage
    When I click on a random product
    Then I should be taken to the product details page
    And the product information should match what was shown on the homepage
