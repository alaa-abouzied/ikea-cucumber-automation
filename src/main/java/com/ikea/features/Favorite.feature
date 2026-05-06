Feature: Add to Favorite

  Scenario: Verify \"Add to Favorite\" button functionality
    Given I am on the IKEA homepage
    When I add a random product to favorites
    And I open the Favorite page
    Then the product should be listed
    And I remove the product from favorites
