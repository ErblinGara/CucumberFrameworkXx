
@GoogleSearch
Feature: Search in Google 

@Smoke
Scenario: Search by typing
			#Given I navigated to google.com
			When I type something in the search box
			And i click on the search button
			Then I can see the results of my search
			And I want to see the number of search results
			
@Regression	
Scenario: Search by voice
		Given I navigated to google.com
		When I type something in the search for
		Then  I can see the results of my search
		And I want to see the number of search results
		
			