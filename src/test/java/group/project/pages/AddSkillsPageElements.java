package group.project.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class AddSkillsPageElements {
	
	@FindBy(xpath = "//button[@class='btn']")
	public WebElement skillsDDBtn;
	
	@FindBy(xpath = "//div[@class='inner show']//li")
	public List<WebElement> skillOptions;
	
	@FindBy(xpath = "//input[@id='years_of_exp']")
	public WebElement yrsOfExpBox;
	
	@FindBy(xpath = "//label[@for='comments']/following-sibling::textarea")
	public WebElement commentBox;
	
	@FindBy(xpath = "//button[text()='Save']")
	public WebElement saveBtn;
	
	
	
	public AddSkillsPageElements() {
		PageFactory.initElements(BaseClass.driver, this);
	}
}
