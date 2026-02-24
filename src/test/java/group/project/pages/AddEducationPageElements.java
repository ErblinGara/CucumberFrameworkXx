package group.project.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;
import com.neotech.testbase.PageInitializer;

public class AddEducationPageElements {
	
	@FindBy(xpath = "//button[@class='btn']")
	public WebElement selectLvlBtn;
	
	@FindBy(xpath = "//div[@class='dropdown-menu show']//li")
	public List<WebElement> eduLevelOptions;
	
	@FindBy(xpath = "//input[@id='institute']")
	public WebElement instituteBox;
	
	@FindBy(xpath = "//input[@id='major']")
	public WebElement majorBox;
	
	@FindBy(xpath = "//input[@id='year']")
	public WebElement yearBox;
	
	@FindBy(xpath = "//input[@id='score']")
	public WebElement scoreBox;
	
	@FindBy (xpath = "//button[text()='Save']")
	public WebElement saveBtn;
	
	
	
	//----------------START-DATE-CALENDAR-------------------------
	
	@FindBy(xpath = "//input[@id='startDate']/following-sibling::div/div/button")
	public WebElement startDateClndrBtn;
	
	@FindBy(xpath = "//label[@for='startDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--month']")
	public WebElement startDateClndrMonthBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--month show']/div//li")
	public List<WebElement> startDateClndrMonthOptions;
	
	@FindBy(xpath = "//label[@for='startDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']")
	public WebElement startDateClndrYearBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--year show']/div//li")
	public List<WebElement> startDateClndrYearOptions;
	
	@FindBy(xpath = "//label[@for='startDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']/../following-sibling::table//td//div")
	public List<WebElement> startDateClndrDayOptions;
	
	//-----------------END-DATE-CALENDAR----------------
	
	@FindBy(xpath = "//input[@id='endDate']/following-sibling::div/div/button")
	public WebElement endDateClndrBtn;
	
	@FindBy(xpath = "//label[@for='endDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--month']")
	public WebElement endDateClndrMonthBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--month show']/div//li")
	public List<WebElement> endDateClndrMonthOptions;
	
	@FindBy(xpath = "//label[@for='endDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']")
	public WebElement endDateYearBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--year show']//span")
	public List<WebElement> endDateYearOptions;
	
	@FindBy(xpath = "//label[@for='endDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']/../following-sibling::table//td//div")
	public List<WebElement> endDateDayOptions;
	
	
	
	public AddEducationPageElements() {
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	
	
	
	
	
	
}
