package group.project.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;
import com.neotech.utils.CommonMethods;

public class AddWorkExperiencePageElements {

	@FindBy(xpath = "//input[@id='employer']")
	public WebElement companyName;

	@FindBy(xpath = "//input[@id='jobtitle']")
	public WebElement jobTitle;

	@FindBy(xpath = "//textarea[@id='comments']")
	public WebElement commentArea;
	
	
	
	//----------------------FROM-CALENDAR-ELEMENTS--------------------------------
	
	@FindBy(xpath = "//input[@id='from_date']/following-sibling::div/div/button")
	public WebElement fromCalendarBtn;
	
	@FindBy(xpath = "//label[@for='from_date']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--month']")
	public WebElement fromCalendarMonthBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--month show']//li")
	public List<WebElement> fromCalendarMonthOptions;
	
	@FindBy(xpath = "//label[@for='from_date']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']")
	public WebElement fromCalendarYearBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--year show']//li")
	public List<WebElement> fromCalendarYearOptions;
	
	@FindBy(xpath = "//label[@for='from_date']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']/../following-sibling::table//td//div")
	public List<WebElement> fromCalendarDayOptions;
	
	
	//----------------------TO-CALENDAR-ELEMENTS--------------------------------
	
	@FindBy(xpath = "//input[@id='to_date']/following-sibling::div/div/button")
	public WebElement toCalendarBtn;
	
	@FindBy(xpath = "//label[@for='to_date']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--month']")
	public WebElement toCalendarMonthBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--month show']//li")
	public List<WebElement> toCalendarMonthOptions;
	
	@FindBy(xpath = "//label[@for='to_date']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']")
	public WebElement toCalendarYearBtn;
	
	@FindBy(xpath = "//label[@for='to_date']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year show']//span")
	public List<WebElement> toCalendarYearOptions;
	
	@FindBy(xpath = "//label[@for='to_date']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']/../following-sibling::table//td//div")
	public List<WebElement> toCalendarDayOptions;
	
	
	@FindBy(xpath = "//button[text()='Save']")
	public WebElement saveBtn;
	
	
	
	

	public AddWorkExperiencePageElements() {
		PageFactory.initElements(BaseClass.driver, this);

	}

}
