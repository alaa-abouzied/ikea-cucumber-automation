Feature: Product Search

  Scenario: Verify that the search bar returns relevant product results
    Given I am on the IKEA homepage
    When I enter "lamp" into the search bar
    And I click the search icon
    Then I should see products related to "lamp"
