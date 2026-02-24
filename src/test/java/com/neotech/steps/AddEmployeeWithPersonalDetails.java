package com.neotech.steps;

import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddEmployeeWithPersonalDetails extends CommonMethods {

	@Then("I am able to modify Employee Details {string}, {string}, {string}, {string}, {string}")
	public void i_am_able_to_modify_employee_details(String driverLicense, String expirationDate, String smoker,
			String gender, String nationality) {
		waitForVisibility(personalDetailsPage.firstNameBox);

		// set the driver license value
		sendText(personalDetailsPage.driverLicense, driverLicense);

		// click on the smoker box if the smoker value is "YES"
		if (smoker.equals("Yes")) {
			click(personalDetailsPage.smokerBox);
		}

		click(personalDetailsPage.nationalityBtn);
		wait(3);

		clickOnElement(personalDetailsPage.nationalityOptions, nationality);

		click(personalDetailsPage.genderBtn);
		wait(3);

		clickOnElement(personalDetailsPage.genderOptions, gender);

		// select gender from genderDD
		// selectDropdown(personalDetailsPage.genderDD, gender);

		String[] dateParts = expirationDate.split("-");

		click(personalDetailsPage.LicExpCalendarIcon);

		click(personalDetailsPage.licExpYearInput);
		wait(3);

		clickOnElement(personalDetailsPage.licExpYearOptions, dateParts[0]);

		click(personalDetailsPage.licExpMonthInput);
		wait(3);

		// How can i convert "02" to "February"
		// How can i select "February" when month is "02"
		// Solution 1: write a method that returns the full month name depending on the
		// input
		// Solution 2: convert month string into an integer, then use that integer value
		// to pick the correct month
		int month = Integer.parseInt(dateParts[1]);
		WebElement monthOption = personalDetailsPage.licExpMonthOptions.get(month - 1);
		click(monthOption);

		// select the day
		int day = Integer.parseInt(dateParts[2]);
		selectCalendarDate(personalDetailsPage.licExpDays, day + "");

		wait(5);

	}

	@Then("I click on Personal Details Save")
	public void i_click_on_personal_details_save() {
		click(personalDetailsPage.saveBtn);
	}

}
