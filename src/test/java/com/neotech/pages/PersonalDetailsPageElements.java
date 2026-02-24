package com.neotech.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.utils.CommonMethods;

public class PersonalDetailsPageElements extends CommonMethods {

	@FindBy(id = "firstName")
	public WebElement firstNameBox;

	@FindBy(xpath = "//label[@for='firstName']")
	public WebElement firstNameLabel;

	@FindBy(id = "pim.navbar.employeeName")
	public WebElement fullName;

	@FindBy(id = "licenseNo")
	public WebElement driverLicense;

	@FindBy(xpath = "//div[@id='emp_gender_inputfileddiv']//input")
	public WebElement genderBtn;

	@FindBy(xpath = "//div[@id='emp_gender_inputfileddiv']//ul/li/span")
	public List<WebElement> genderOptions;

	@FindBy(id = "emp_gender")
	public WebElement genderDD;

	@FindBy(xpath = "//div[@id='nation_code_inputfileddiv']//input")
	public WebElement nationalityBtn;

	@FindBy(xpath = "//div[@id='nation_code_inputfileddiv']//ul/li/span")
	public List<WebElement> nationalityOptions;

	@FindBy(xpath = "//input[@id='emp_dri_lice_exp_date']/following-sibling::span//i")
	public WebElement LicExpCalendarIcon;

	@FindBy(xpath = "//div[@class='select-wrapper picker__select--year']//input")
	public WebElement licExpYearInput;

	@FindBy(xpath = "//div[@class='select-wrapper picker__select--year']//ul/li/span")
	public List<WebElement> licExpYearOptions;

	@FindBy(xpath = "//div[@class='select-wrapper picker__select--month']//input")
	public WebElement licExpMonthInput;

	@FindBy(xpath = "//div[@class='select-wrapper picker__select--month']//ul/li/span")
	public List<WebElement> licExpMonthOptions;
	
	@FindBy(xpath = "//input[@id='emp_dri_lice_exp_date']/following-sibling::span//table//tr//td")
	public List<WebElement> licExpDays;

	@FindBy(xpath = "//label[text()='Smoker']")
	public WebElement smokerBox;
	
	@FindBy(xpath = "//form[@id='pimPersonalDetailsForm']//button[@type='submit']")
	public WebElement saveBtn;
	
	@FindBy(xpath = "//a[@id='top-menu-trigger']")
	public WebElement moreDD;
	
	@FindBy(xpath = "//ul[@id='top-menu-overflow']//li//a//span[text()='Qualifications']/parent::a")
	public WebElement qualificationsBtn;
	
	public PersonalDetailsPageElements() {
		PageFactory.initElements(driver, this);
	}

}
