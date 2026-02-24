package group.project.pages;


import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class QualificationsPageElements {
	
	@FindBy (xpath = "//span[text()='Work Experience']")
	public WebElement workExperienceTable;
	
	
	@FindBy(xpath = "//div[@class='qulifications-add-button fixed-action-btn floating-add-btn']/a")
	public WebElement hoverPlus;
	
	@FindBy(xpath = "//ul[@id='additem-options-dropdown-qualifications']/li/a[text()='Work Experience']")
	public WebElement workExperienceBtn;
	
	@FindBy(xpath = "//ul[@id='additem-options-dropdown-qualifications']/li/a[text()='Education']")
	public WebElement educationBtn;
	
	@FindBy(xpath = "//ul[@id='additem-options-dropdown-qualifications']/li/a[text()='Skill']")
	public WebElement skillBtn;
	
	@FindBy(xpath = "//ul[@id='additem-options-dropdown-qualifications']/li/a[text()='Language']")
	public WebElement languageBtn;
	
	@FindBy(xpath = "//ul[@id='additem-options-dropdown-qualifications']/li/a[text()='License']")
	public WebElement licenseBtn;
	
	@FindBy(xpath = "//label[@for='checkbox_workExperience_1']")
	public WebElement workExpBox;
	
	@FindBy(xpath = "//crud-panel[@panelinfo='qualifications.panelInfo.workExperienceInfo']//tbody//tr/td")
	public List<WebElement> workExpTableCellInfo;
	
	@FindBy(xpath = "//crud-panel[@panelinfo='qualifications.panelInfo.workExperienceInfo']//tbody//tr")
	public List<WebElement> workExpTableRowInfo;
	
	@FindBy(xpath = "//div[text()='Successfully Saved']")
	public WebElement savedSuccessfullyMessage;
	
	@FindBy(xpath = "//crud-panel[@panelinfo='qualifications.panelInfo.educationInfo']//tbody//tr")
	public List<WebElement> educationRowInfo;
	
	
	
	public QualificationsPageElements() {
		PageFactory.initElements(BaseClass.driver, this);
	}
	

}
