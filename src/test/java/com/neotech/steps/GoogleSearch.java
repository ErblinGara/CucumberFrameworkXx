package com.neotech.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleSearch {
	
	@Given ("I navigated to google.com")
	public void i_navigated_to_google_com() {
		System.out.println("I go to google.com");
	}
	
	@When("I type something in the search box")
	public void i_type_something_in_the_search_box() {
	    System.out.println("I search for books");
	}

	@When("i click on the search button")
	public void i_click_on_the_search_button() {
	   System.out.println("I click the search button");
	}

	@Then("I can see the results of my search")
	public void i_can_see_the_results_of_my_search() {
	  System.out.println("Validate the results of my search");
	}

	@Then("I want to see the number of search results")
	public void i_want_to_see_the_number_of_search_results() {
	   System.out.println("Count the number of results");
	}
	
	@When("I type something in the search for")
	public void i_type_something_in_the_search_for() {
	    System.out.println("I say BMW images");
	}

}
