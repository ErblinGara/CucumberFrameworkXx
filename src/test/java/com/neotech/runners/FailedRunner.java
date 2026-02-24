package com.neotech.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
			//we specify the path to the feature files
			features = "target/failed.txt",
			
			// we specify the path to the step definitions
			glue = "com.neotech.steps",
			
			
			
		
			
			plugin = {
				//prints the Gherkin scenario steps into the console
				"pretty",
				//creates html report inside the project
				"html: target/cucumber-default-report.html",
				//stores all step details in a json file
				"json: target/cucumber.json"
				
			}
			
			
			
		)




public class FailedRunner {
	
	

}
