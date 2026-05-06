Feature: User Login

  Scenario: Verify that an existing user can log in
    Given I am on the IKEA homepage
    When I click on the "Login" button
    And I enter valid email and password
    And I click on the "Login" button to submit
    Then I should be logged in successfully
