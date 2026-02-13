@EmployeeSearch
Feature: Search Employee

  @sprint5
  Scenario: Search for Employee by ID
    Given The user is logged in with valid credentials
    And The user navigates to the employee list page
    When the user enters valid employee ID
    And clicks on the search button
    Then the employee information is dispalyed

  Scenario: Search for Employee by Name
    Given The user is logged in with valid credentials
    And The user navigates to the employee list page
    When the user enters valid employee Name
    And clicks on the search button
    Then the employee information is dispalyed
