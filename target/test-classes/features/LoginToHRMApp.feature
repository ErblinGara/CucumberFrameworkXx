Feature: Login Functionality

  @Regression
  Scenario: Valid login to HRM
    #Given  I navigate to HRM website
    When I enter a vaild username
    And I enter a valid password
    And I click the submit button
    Then I validate that i am logged in

  #And I quit the browser
  @Smoke
  Scenario: Valid login to HRM
    #Given  I navigate to HRM website
    When I enter a vaild username
    And I enter an  invalid password
    # And I click the submit button
    Then I validate that Invalid Credentials is displayed

  #And I quit the browser
  @HW3_1
  Scenario Outline: Login using Scenario Outline and Example
    When I enter a valid "<username>" and "<password>"
    And I click the submit button
    Then I verify that "<employeeName>" is shown

    Examples: 
      | username | password    | employeeName     |
      | admin    | Neotech@123 | Jacqueline White |
      | john123  | john123456  | John Man         |

  @HW3_2
  Scenario: Login using DataTable
    When user enters a username and password and clicks the submit button and i verify the employee name
      | username | password    | employeeName     |
      | admin    | Neotech@123 | Jacqueline White |
      | john123  | john123456  | John Man         |
