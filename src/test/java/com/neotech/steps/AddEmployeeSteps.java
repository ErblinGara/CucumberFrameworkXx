package com.neotech.steps;

import java.util.List;
import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.By;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.Constant;
import com.neotech.utils.ExcelUtility;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddEmployeeSteps extends CommonMethods {

	@Given("user navigates to AddEmployee page")
	public void user_navigates_to_add_employee_page() {
		click(dashboardPage.PIM);
		click(dashboardPage.addEmployeeLink);
	}

	@When("user enters employee first name and last name")
	public void user_enters_employee_first_name_and_last_name() {
		sendText(addEmployeePage.firstName, "John");
		sendText(addEmployeePage.lastName, "Gotti");
		wait(2);

	}

	@When("user selects a location")
	public void user_selects_a_location() {
		click(addEmployeePage.location);
		click(driver.findElement(By.linkText("Australian Regional HQ")));
	}

	@When("user clicks on save button")
	public void user_clicks_on_save_button() {
		click(addEmployeePage.saveButton);

	}

	@Then("validate that employee is added successfully")
	public void validate_that_employee_is_added_successfully() {
		waitForVisibility(personalDetailsPage.fullName);

		String expected = "John Gotti";
		String actual = personalDetailsPage.fullName.getText();

		Assert.assertEquals("The employee name does NOT match", expected, actual);

	}

	@When("user enters employee first name {string} and last name {string}")
	public void user_enters_employee_first_name_and_last_name(String firstName, String lastName) {
		sendText(addEmployeePage.firstName, firstName);
		sendText(addEmployeePage.lastName, lastName);
		wait(2);
	}

	@Then("validate that employee {string} is added successfully")
	public void validate_that_employee_is_added_successfully(String fullName) {
		waitForVisibility(personalDetailsPage.fullName);
		String expected = fullName;
		String actual = personalDetailsPage.fullName.getText();

		Assert.assertEquals("Full name does NOT match", expected, actual);
	}

	@When("click on Create Login Details")
	public void click_on_create_login_details() {
		click(addEmployeePage.loginDetailsToggle);
	}

	@When("user provides credentials")
	public void user_provides_credentials() {
		sendText(addEmployeePage.username, "DeLima21321");
		sendText(addEmployeePage.password, "Ronaldo123");
		sendText(addEmployeePage.confirmPassword, "Ronaldo123");

	}

	@When("user enters employee {string}, {string} and {string}")
	public void user_enters_employee_and(String firstName, String middleName, String lastName) {
		sendText(addEmployeePage.firstName, firstName);
		sendText(addEmployeePage.middleName, middleName);
		sendText(addEmployeePage.lastName, lastName);
		wait(2);
	}

	@Then("validate that {string} and {string} is added successfully")
	public void validate_that_and_is_added_successfully(String firstName, String lastName) {
		waitForVisibility(personalDetailsPage.fullName);
		String expected = firstName + " " + lastName;
		String actual = personalDetailsPage.fullName.getText();

		Assert.assertEquals("Full name does NOT match", expected, actual);

	}

	@When("user enters employee details and clicks on save and validates it is added")
	public void user_enters_employee_details(DataTable table) {
		List<Map<String, String>> addEmployeeList = table.asMaps();
		for (Map<String, String> employee : addEmployeeList) {
			System.out.println(employee);
			sendText(addEmployeePage.firstName, employee.get("FirstName"));
			sendText(addEmployeePage.middleName, employee.get("MiddleName"));
			sendText(addEmployeePage.lastName, employee.get("LastName"));

			click(addEmployeePage.location);
			click(driver.findElement(By.linkText("Australian Regional HQ")));
			wait(2);

			click(addEmployeePage.saveButton);

			waitForVisibility(personalDetailsPage.fullName);

			String expected = employee.get("FirstName") + " " + employee.get("LastName");
			String actual = personalDetailsPage.fullName.getText();
			Assert.assertEquals("Full name does NOT match", expected, actual);

			wait(2);

			click(dashboardPage.addEmployeeLink);

		}

	}

	@When("user enters employee data from {string} sheet and saves the page")
	public void user_enters_employee_data_from_sheet_and_saves_the_page(String sheetName) {
		waitForVisibility(addEmployeePage.firstName);
		String path = Constant.DATA_FILEPATH + "Excel.xlsx";

		List<Map<String, String>> excelData = ExcelUtility.excelIntoListOfMaps(path, sheetName);

		// loop over the excel data and add each employee
		for (Map<String, String> employee : excelData) {
			// add the employee
			sendText(addEmployeePage.firstName, employee.get("FirstName"));
			sendText(addEmployeePage.lastName, employee.get("LastName"));
			String location = employee.get("Location");
			String username = employee.get("Username");
			String password = employee.get("Password");

			click(addEmployeePage.location);
			click(driver.findElement(By.linkText(location)));
			wait(2);

			click(addEmployeePage.loginDetailsToggle);
			wait(2);

			sendText(addEmployeePage.username, username);
			sendText(addEmployeePage.password, password);
			sendText(addEmployeePage.confirmPassword, password);

			click(addEmployeePage.saveButton);

			// assert the new employee is added
			waitForVisibility(personalDetailsPage.fullName);

			String expected = employee.get("FirstName") + " " + employee.get("LastName");
			String actual = personalDetailsPage.fullName.getText();

			Assert.assertEquals("Full name does NOT match", expected, actual);

			// at this point we have to open the add employee page again for the next
			// employee to be added
			click(dashboardPage.addEmployeeLink);
			wait(1);

		}
	}

}
