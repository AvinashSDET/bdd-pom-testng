package com.mycompany.tests.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

 @CucumberOptions(
		 features = "src/main/resources/features",
		 glue = {"com.mycompany.tests.stepdefs", "com.mycompany.tests.hooks"},
		 plugin = {"pretty", "html:target/cucumber-report.html"},
		 monochrome = true
		 
		 )

public class TestRunner extends AbstractTestNGCucumberTests
{
  
}
