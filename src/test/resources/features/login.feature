@SmokeTest
Feature: Customer Login Scenarios

  Scenario: Invalid login shows error
    Given I am on the login page
    When I log in with username "smkale13@gmail.com" and password "Apple@786"
    And I click on sign in button
    Then I should see a login error