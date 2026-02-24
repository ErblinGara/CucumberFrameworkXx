package Group1Project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class AddSkillsSteps extends CommonMethods{
	
	@When("i click on Skill")
	public void i_click_on_skill() {
	    click(qualificationsPage.skillBtn);
	}
	
	@When("i select the skill option")
	public void i_select_the_skill_option() {
	    click(addSkillsPage.skillsDDBtn);
	    
	    clickOnElement(addSkillsPage.skillOptions, "Accounting");
	}
	
	@When("i enter years of experience")
	public void i_enter_years_of_experience() {
	   sendText(addSkillsPage.yrsOfExpBox, "4");
	}
	
	@When("i enter a comment on Skills page")
	public void i_enter_a_comment_on_skills_page() {
	    sendText(addSkillsPage.commentBox, "I'm highly skills on skiing, you better hire me as a programmer");
	}
	
	
	
	@Then("i validate information is displayed on Skills table")
	public void i_validate_information_is_displayed_on_skills_table() {
		String expected = "Accounting";

		List<WebElement> rows = driver.findElements(
		    By.xpath("//crud-panel[@panelinfo='qualifications.panelInfo.skillsInfo']//tbody//tr")
		);

		WebElement firstRow = rows.get(0);
		
		WebElement lvlCell = firstRow.findElement(By.xpath("./td[2]"));
		
		String actualText = lvlCell.getText().trim();

		
		Assert.assertEquals("Newly added education level does not match", expected, actualText);
	}


}
