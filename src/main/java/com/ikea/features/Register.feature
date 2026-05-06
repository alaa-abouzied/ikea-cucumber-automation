Feature: User Registration

  Scenario: Verify that a new user can register successfully
    Given I am on the IKEA homepage
    When I click on the "profile" icon
    When I click on the "Create Account" link
    And I enter valid registration details
    And I click on the "Register" button
    Then I should be registered and redirected to the homepage
