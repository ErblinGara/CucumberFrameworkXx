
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
		And I click the submit button
		Then I validate that Invalid Credentials is displayed
		#And I quit the browser
			