package Group1Project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class AddLicenseSteps extends CommonMethods{
	
	@When("i click on License")
	public void i_click_on_license() {
	    click(qualificationsPage.licenseBtn);
	}
	@When("i select License type")
	public void i_select_license_type() {
	    click(addLicensePage.licenseTypeDDBtn);
	    clickOnElement(addLicensePage.licenseTypeDDOptions, "Social Work License");
	}
	@When("i enter License number")
	public void i_enter_license_number() {
	    sendText(addLicensePage.licenseNrBox, "LAM123124");
	}
	@When("i select Issued Date")
	public void i_select_issued_date() {
	    click(addLicensePage.issuedDateBtn);
	    click(addLicensePage.issuedDateMonthBtn);
	    clickOnElement(addLicensePage.issuedDateMonthOptions, "April");
	    
	    click(addLicensePage.issuedDateYearBtn);
	    clickOnElement(addLicensePage.issuedDateYearOptions, "2024");
	    
	    clickOnElement(addLicensePage.issuedDateDayOptions, "21");
	}
	@When("i select Expiry Date")
	public void i_select_expiry_date() {
		click(addLicensePage.expiryDateBtn);
	    click(addLicensePage.expiryDateMonthBtn);
	    clickOnElement(addLicensePage.expiryDateMonthOptions, "September");
	    
	    click(addLicensePage.expiryDateYearBtn);
	    clickOnElement(addLicensePage.expiryDateYearOptions, "2032");
	    
	    clickOnElement(addLicensePage.expiryDateDayOptions, "12");
	}
	@Then("i validate information is displayed on Licese table")
	public void i_validate_information_is_displayed_on_licese_table() {
		String expected = "Social Work License";

		List<WebElement> rows = driver.findElements(
		    By.xpath("//crud-panel[@panelinfo='qualifications.panelInfo.licenseInfo']//tbody//tr")
		);

		WebElement firstRow = rows.get(0);
		
		WebElement lvlCell = firstRow.findElement(By.xpath("./td[2]"));
		
		String actualText = lvlCell.getText().trim();

		
		Assert.assertEquals("Newly added education level does not match", expected, actualText);
	}

}
