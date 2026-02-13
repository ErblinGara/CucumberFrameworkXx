package com.neotech.steps;

import org.openqa.selenium.By;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EmployeeSearch extends CommonMethods {

	@Given("The user is logged in with valid credentials")
	public void the_user_is_logged_in_with_valid_credentials() {
		loginPage.adminLogin();
	}

	@Given("The user navigates to the employee list page")
	public void the_user_navigates_to_the_employee_list_page() {
		click(dashboardPage.PIM);
		click(dashboardPage.employeeList);
	}

	@When("the user enters valid employee ID")
	public void the_user_enters_valid_employee_id() {
		sendText(employeeListPage.searchBox, "0044");

	}

	@When("the user enters valid employee Name")
	public void the_user_enters_valid_employee_name() {
		sendText(employeeListPage.searchBox, "Odis Adalwin");
	}

	@When("clicks on the search button")
	public void clicks_on_the_search_button() {
		click(employeeListPage.searchButton);
	}

	@Then("the employee information is dispalyed")
	public void the_employee_information_is_dispalyed() {
		System.out.println("Yes its displayed");
		wait(5);
	}

}
