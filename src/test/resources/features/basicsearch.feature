@SmokeTest
Feature: Basic Search Scenarios

  Scenario: Basic Search
    Given I am on the home page
    When I am basic searching "computers"
    Then I click on search button