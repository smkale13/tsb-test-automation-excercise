@SmokeTest
Feature: List an item Scenarios

  Scenario: List an item
    Given I click on start a listing
    When I logging in with username "smkale13@gmail.com" and password "Apple@786"
    And I click on login button
    Then I should see a login error page