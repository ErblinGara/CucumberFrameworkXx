package group.project.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class AddLicensePageElements {
	
	@FindBy(xpath = "//label[text()='License Type']/../div/button")
	public WebElement licenseTypeDDBtn;
	
	@FindBy(xpath = "//label[text()='License Type']/../div//a")
	public List<WebElement> licenseTypeDDOptions;
	
	@FindBy(xpath = "//input[@id='licenseNo']")
	public WebElement licenseNrBox;
	
	
	//----------------------ISSUED-DATE-ELEMENTS---------------------------------
	@FindBy(xpath = "//input[@id='licenseIssuedDate']/following-sibling::div/div/button")
	public WebElement issuedDateBtn;
	
	@FindBy(xpath = "//label[@for='licenseIssuedDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--month']")
	public WebElement issuedDateMonthBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--month show']//li")
	public List<WebElement> issuedDateMonthOptions;
	
	@FindBy(xpath = "//label[@for='licenseIssuedDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']")
	public WebElement issuedDateYearBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--year show']//li")
	public List<WebElement> issuedDateYearOptions;
	
	@FindBy(xpath = "//label[@for='licenseIssuedDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']/../following-sibling::table//td//div")
	public List<WebElement> issuedDateDayOptions;
	
	//---------------------EXPIRY-DATE-ELEMENTS
	
	@FindBy(xpath = "//input[@id='licenseExpiryDate']/following-sibling::div/div/button")
	public WebElement expiryDateBtn;
	
	@FindBy(xpath = "//label[@for='licenseExpiryDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--month']")
	public WebElement expiryDateMonthBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--month show']//li")
	public List<WebElement> expiryDateMonthOptions;
	
	@FindBy(xpath = "//label[@for='licenseExpiryDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']")
	public WebElement expiryDateYearBtn;
	
	@FindBy(xpath = "//div[@class='dropdown bootstrap-select picker__select--year show']//li")
	public List<WebElement> expiryDateYearOptions;
	
	@FindBy(xpath = "//label[@for='licenseExpiryDate']/following-sibling::div/div//div[@class='dropdown bootstrap-select picker__select--year']/../following-sibling::table//td//div")
	public List<WebElement> expiryDateDayOptions;
	
	
	
	
	
	
	
	public AddLicensePageElements() {
		PageFactory.initElements(BaseClass.driver, this);
	}
}
