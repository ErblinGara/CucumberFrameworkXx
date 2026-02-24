package group.project.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class AddLanguagePageElements {

	@FindBy(xpath = "//label[text()='Language']/../div/button")
	public WebElement languageDDBtn;

	@FindBy(xpath = "//label[text()='Language']/../div//a")
	public List<WebElement> languageDDOptions;

	@FindBy(xpath = "//label[text()='Skill']/../div/button")
	public WebElement SkillDDBtn;

	@FindBy(xpath = "//label[text()='Skill']/../div//a")
	public List<WebElement> skillDDOptions;

	@FindBy(xpath = "//label[text()='Fluency Level']/../div/button")
	public WebElement fluencyDDBtn;

	@FindBy(xpath = "//label[text()='Fluency Level']/../div//a")
	public List<WebElement> fluencyDDOptions;

	@FindBy(xpath = "//label[@for='comments']/following-sibling::textarea")
	public WebElement commentAreaBox;
	
	
	public AddLanguagePageElements() {
		PageFactory.initElements(BaseClass.driver, this);
	}

}
