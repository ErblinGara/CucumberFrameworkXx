package com.neotech.steps;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import junit.framework.Assert;

public class DashboardSteps extends CommonMethods{
	
	
	
	@Then("I want to validate the items on the left menu")
	public void i_want_to_validate_the_items_on_the_left_menu(DataTable menuItems) {
	   List<String> expectedList = menuItems.asList();
	   
	   click(dashboardPage.moreMenuItem);
	   wait(3);
	   
	   List<String> actualList = new ArrayList<>();
	   
	   for(WebElement el : dashboardPage.menuList) {
		   actualList.add(el.getText());
	   }
	   
	   System.out.println("Expected " + expectedList);
	   System.out.println("Actual " + actualList);
	   
	   Assert.assertEquals(expectedList, actualList);
	}

}
