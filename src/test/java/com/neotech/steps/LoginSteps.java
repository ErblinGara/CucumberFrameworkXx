package com.neotech.steps;

import java.util.List;
import java.util.Map;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class LoginSteps extends CommonMethods {

	@Given("I navigate to HRM website")
	public void i_navigate_to_hrm_website() {
		setUp();
	}

	@When("I enter a vaild username")
	public void i_navigated_to_username() {
		sendText(loginPage.username, ConfigsReader.getProperty("username"));
	}

	@When("I enter a valid password")
	public void i_enter_a_valid_password() {
		sendText(loginPage.password, ConfigsReader.getProperty("password"));
	}
	
	@When("I enter an  invalid password")
	public void i_enter_an_invalid_password() {
		sendText(loginPage.password, "sdwqewq");
	}

	@When("I click the submit button")
	public void i_click_the_submit_button() {
		click(loginPage.loginBtn);
	}

	@Then("I validate that i am logged in")
	public void i_validate_that_i_am_logged_in() {
		String expected = "Jacqueline White";
		String actual = dashboardPage.accountName.getText();
		if (expected.equals(actual)) {
			System.out.println("Test passed");
		} else {
			System.out.println("Test failed");
		}
	}
	
	@Then("I validate that Invalid Credentials is displayed")
	public void i_validate_that_invalid_credentials_is_displayed() {
	    loginPage.invalidPassword.isDisplayed();
	}

	@Then("I quit the browser")
	public void i_quit_the_browser() {
		tearDown();
	}
	
	@When("I enter a valid {string} and {string}")
	public void i_enter_a_valid_and(String username, String password) {
	    sendText(loginPage.username, username);
	    sendText(loginPage.password, password);
	    
	}
	
	
	@Then("I verify that {string} is shown")
	public void i_verify_that_is_shown(String employeeName) {
		String actualName = dashboardPage.accountName.getText();
		
		Assert.assertEquals("The name does NOT match", employeeName, actualName);
	    
	}
	
	@When("user enters a username and password and clicks the submit button and i verify the employee name")
	public void user_enters_a_username_and_password_and_clicks_the_submit_button_and_i_verify_the_employee_name(DataTable employees) {
	    
		//TODO:
		// for every row in employees dataTable 
		// send login credentials
		// click the login button
		// verify the employee name
		// logout
		
		//convert dataTable into a list of Mapls object
		List<Map<String, String>> employeeList = employees.asMaps();
		
		for(Map<String, String> employee: employeeList) {
			System.out.println("Logging in with " + employee.get("username") + " and password " + employee.get("password"));
			
			sendText(loginPage.username, employee.get("username"));
			sendText(loginPage.password, employee.get("password"));
			
			click(loginPage.loginBtn);
			wait(1);
			
			String actualName = dashboardPage.accountName.getText();
			Assert.assertEquals("",employee.get("employeeName"), actualName);
			
			//logout
			click(dashboardPage.accountMenu);
			click(dashboardPage.logout);
		}
		
		
		
		
	
	}	
		



}
