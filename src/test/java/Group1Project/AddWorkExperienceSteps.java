package Group1Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class AddWorkExperienceSteps extends CommonMethods {

	@Given("The user is logged in with admin credentials")
	public void the_user_is_logged_in_with_admin_credentials() {
		loginPage.adminLogin();
	}

	@Given("i navigate to Personal Details Page")
	public void i_navigate_to_personal_details_page() {
		click(dashboardPage.myInfo);
		waitForVisibility(personalDetailsPage.firstNameBox);
	}

	@Given("i click the More button")
	public void i_click_the_more_button() {
		click(personalDetailsPage.moreDD);

	}

	@Then("i navigate to Qualifications Page")
	public void i_navigate_to_qualifications_page() {
		waitForClickablity(personalDetailsPage.qualificationsBtn);
		click(personalDetailsPage.qualificationsBtn);

	}

	@When("i hover over the plus sign")
	public void i_hover_over_the_plus_sign() {

		waitForVisibility(qualificationsPage.workExperienceTable);
		Actions actions = new Actions(driver);
		actions.moveToElement(qualificationsPage.hoverPlus).click().perform();
		wait(5);
	}

	@When("i click on Work Experience")
	public void i_click_on_work_experience() {
		waitForClickablity(qualificationsPage.workExperienceBtn);
		click(qualificationsPage.workExperienceBtn);
	}

	@Then("i enter Company name")
	public void i_enter_company_name() {
		sendText(addWorkExperiencePage.companyName, "Olala");
	}

	@Then("i enter Job title")
	public void i_enter_job_title() {
		sendText(addWorkExperiencePage.jobTitle, "QA Engineer");
	}

	@Then("i enter from calendar dates")
	public void i_enter_from_calendar_dates() {
		click(addWorkExperiencePage.fromCalendarBtn);
		click(addWorkExperiencePage.fromCalendarMonthBtn);
		clickOnElement(addWorkExperiencePage.fromCalendarMonthOptions, "March");

		click(addWorkExperiencePage.fromCalendarYearBtn);
		clickOnElement(addWorkExperiencePage.fromCalendarYearOptions, "2030");

		clickOnElement(addWorkExperiencePage.fromCalendarDayOptions, "13");
	}

	@Then("i enter to calendar dates")
	public void i_enter_to_calendar_dates() {
		click(addWorkExperiencePage.toCalendarBtn);
		click(addWorkExperiencePage.toCalendarMonthBtn);
		clickOnElement(addWorkExperiencePage.toCalendarMonthOptions, "October");

		click(addWorkExperiencePage.toCalendarYearBtn);
		clickOnElement(addWorkExperiencePage.toCalendarYearOptions, "2045");

		clickOnElement(addWorkExperiencePage.toCalendarDayOptions, "25");
		wait(3);
	}

	@Then("i enter a comment")
	public void i_enter_a_comment() {
		sendText(addWorkExperiencePage.commentArea, "Welcome to my very important resume");
	}

	@Then("i click on the save button")
	public void i_click_on_the_save_button() {
		click(addWorkExperiencePage.saveBtn);
		waitForVisibility(qualificationsPage.savedSuccessfullyMessage);
		wait(7);
	}

	@Then("i validate information is displayed on Work Experience table")
	public void i_validate_information_is_displayed_on_work_experience_table() {
		String expected = "Olala";

		for (int i = 0; i < qualificationsPage.workExpTableRowInfo.size(); i++) {
			String companyNameCellxPath = "//crud-panel[@panelinfo='qualifications.panelInfo.workExperienceInfo']//tbody//tr/td[2]";
			WebElement companyCell = driver.findElement(By.xpath(companyNameCellxPath));

			Assert.assertEquals("Element is NOT displayed", expected, companyCell.getText());
		}

	}

}
