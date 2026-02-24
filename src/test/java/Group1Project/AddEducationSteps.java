package Group1Project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class AddEducationSteps extends CommonMethods {

	@When("i click on Education")
	public void i_click_on_education() {
		click(qualificationsPage.educationBtn);
	}

	@Then("i select Level of education")
	public void i_select_level_of_education() {
		click(addEducationPage.selectLvlBtn);
		
		String degreeLevel = "Master's Degree";
		clickOnElement(addEducationPage.eduLevelOptions, degreeLevel);

	}

	@Then("i enter Institute name")
	public void i_enter_institute_name() {
		sendText(addEducationPage.instituteBox, "Neotech Academy");
	}

	@Then("i enter MajorSpecialization")
	public void i_enter_major_specialization() {
		sendText(addEducationPage.majorBox, "Quantum Engineering");
	}

	@Then("i enter Year")
	public void i_enter_year() {
		sendText(addEducationPage.yearBox, "2023");
	}

	@Then("i enter GPAscore")
	public void i_enter_gp_ascore() {
		sendText(addEducationPage.scoreBox, "4.23");
	}

	@Then("i select Start calendar dates")
	public void i_select_start_calendar_dates() {
		click(addEducationPage.startDateClndrBtn);
		click(addEducationPage.startDateClndrMonthBtn);
		clickOnElement(addEducationPage.startDateClndrMonthOptions, "September");

		click(addEducationPage.startDateClndrYearBtn);
		clickOnElement(addEducationPage.startDateClndrYearOptions, "2023");

		clickOnElement(addEducationPage.startDateClndrDayOptions, "13");
	}

	@Then("i select End calendar dates")
	public void i_select_end_calendar_dates() {
		click(addEducationPage.endDateClndrBtn);
		click(addEducationPage.endDateClndrMonthBtn);
		clickOnElement(addEducationPage.endDateClndrMonthOptions, "August");

		click(addEducationPage.endDateYearBtn);
		clickOnElement(addEducationPage.endDateYearOptions, "2025");

		clickOnElement(addEducationPage.endDateDayOptions, "21");
	}

	

	@Then("i validate information is displayed on Education table")
	public void i_validate_information_is_displayed_on_education_table() {
		String expected = "Master's Degree";

		List<WebElement> rows = driver.findElements(
		    By.xpath("//crud-panel[@panelinfo='qualifications.panelInfo.educationInfo']//tbody//tr")
		);

		WebElement firstRow = rows.get(0);
		
		WebElement lvlCell = firstRow.findElement(By.xpath("./td[2]"));
		
		String actualText = lvlCell.getText().trim();

		
		Assert.assertEquals("Newly added education level does not match", expected, actualText);
	}

}
