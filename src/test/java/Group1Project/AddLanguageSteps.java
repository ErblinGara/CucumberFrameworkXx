package Group1Project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class AddLanguageSteps extends CommonMethods{
	
	@When("i click on Language")
	public void i_click_on_language() {
	    click(qualificationsPage.languageBtn);
	}
	@When("i select the Language")
	public void i_select_the_language() {
	   click(addLanguagePage.languageDDBtn);
	   clickOnElement(addLanguagePage.languageDDOptions, "Japanese");
	}
	@When("i select the skill for Language")
	public void i_select_the_skill_for_language() {
		click(addLanguagePage.SkillDDBtn);
		clickOnElement(addLanguagePage.skillDDOptions, "Reading");
	    
	}
	@When("i select Fluency level")
	public void i_select_fluency_level() {
	    click(addLanguagePage.fluencyDDBtn);
	    clickOnElement(addLanguagePage.fluencyDDOptions, "Poor");
	}
	@When("i enter a comment on Language")
	public void i_enter_a_comment_on_language() {
	  sendText(addLanguagePage.commentAreaBox, "I actually tried to learn Japanese");
	}
	
	@Then("i validate information is displayed on Languages table")
	public void i_validate_information_is_displayed_on_languages_table() {
		String expected = "Japanese";

		List<WebElement> rows = driver.findElements(
		    By.xpath("//crud-panel[@panelinfo='qualifications.panelInfo.languagesinfo']//tbody//tr")
		);

		WebElement firstRow = rows.get(0);
		
		WebElement lvlCell = firstRow.findElement(By.xpath("./td[2]"));
		
		String actualText = lvlCell.getText().trim();

		
		Assert.assertEquals("Newly added education level does not match", expected, actualText);
	}

}
