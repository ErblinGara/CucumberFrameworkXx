package com.neotech.steps;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends CommonMethods{
	
	@Before
	public void start() {
		setUp();
		
	}
	
	@After
	public void end(Scenario scenario) {
		
		byte [] screenShot;
		
		if(scenario.isFailed()) {
			screenShot = takeScreenshot("FAILED_" + scenario.getName() + ".png"); 
		} else {
			screenShot = takeScreenshot("PASSED_" + scenario.getName() + ".png"); 
		}
		
		scenario.attach(screenShot, "image/png", scenario.getName());
		
		tearDown();
	}

}
