# Author: Neotech Academy
Feature: Add Employee Feature
  I want to test Add Emplyee Functionality

  Background: 
    Given The user is logged in with valid credentials
    And user navigates to AddEmployee page

  Scenario: Add Employee with first and last name
    When user enters employee first name and last name
    And user selects a location
    And user clicks on save button
    Then validate that employee is added successfully

  @AddEmployee
  Scenario: Add Employee with first and last name
    When user enters employee first name "Cristiano" and last name "Ronaldo"
    And user selects a location
    And user clicks on save button
    Then validate that employee "Cristiano Ronaldo" is added successfully

  @Third
  Scenario: Add Employee with first and last name
    When user enters employee first name "Erblin" and last name "Gara"
    And user selects a location
    And click on Create Login Details
    And user provides credentials
    And user clicks on save button
    Then validate that employee "Erblin Gara" is added successfully

  @ScenarioOutline
  Scenario Outline: Add Employee with first and last name
    When user enters employee "<FirstName>", "<MiddleName>" and "<LastName>"
    And user selects a location
    And user clicks on save button
    Then validate that "<FirstName>" and "<LastName>" is added successfully

    Examples: 
      | FirstName | MiddleName | LastName |
      | Donald    | J          | Trump    |
      | Joe       | R          | Biden    |
      | Barack    | H          | Obama    |

  @usingDataTable
  Scenario: I validate employee is added
    When user enters employee details and clicks on save and validates it is added
      | FirstName | MiddleName | LastName  |
      | Fizan     | J          | Klloshari |
      | Joe       | R          | Fraizer   |
      | Melos     | H          | Gorani    |
      | Gaqe      | Q          | Sokoli    |

  @excelScenario
  Scenario: Add multiple employees using an excel file as data source
    When user enters employee data from "Employee" sheet and saves the page
