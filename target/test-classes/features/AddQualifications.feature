# Author: Erblin Gara
Feature: Add Qualifications feature

  Background: Admin log-in and navigate to MyInfo
    Given The user is logged in with admin credentials
    And i navigate to Personal Details Page
    And i click the More button
    Then i navigate to Qualifications Page
    When i hover over the plus sign
    

  @WorkExperience
  Scenario: Add Work Experience
    And i click on Work Experience
    Then i enter Company name
    And i enter Job title
    And i enter from calendar dates
    And i enter to calendar dates
    And i enter a comment
    And i click on the save button
    Then i validate information is displayed on Work Experience table

  @Education
  Scenario: Add Education level
    And i click on Education
    Then i select Level of education
    And i enter Institute name
    And i enter MajorSpecialization
    And i enter Year
    And i enter GPAscore
    And i select Start calendar dates
    And i select End calendar dates
    And i click on the save button
    Then i validate information is displayed on Education table

  @Skills
  Scenario: Add Skills 
    And i click on Skill
    And i select the skill option
    And i enter years of experience
    And i enter a comment on Skills page
    And i click on the save button
    Then i validate information is displayed on Skills table

  @Language
  Scenario: Add Language
    And i click on Language
    And i select the Language
    And i select the skill for Language
    And i select Fluency level
    And i enter a comment on Language
    And i click on the save button
    Then i validate information is displayed on Languages table
    
    @License
    Scenario: Add License
    And i click on License
    And i select License type
    And i enter License number
    And i select Issued Date
    And i select Expiry Date
    And i click on the save button
    Then i validate information is displayed on Licese table
    
