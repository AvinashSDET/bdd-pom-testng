package com.mycompany.tests.hooks;
//Hooks (setup/teardown + screenshots)
import com.mycompany.framework.drivers.DriverFactory;

import io.cucumber.java.Before;

public class Hooks 
{
	@Before
  public void setUp()
  {
		DriverFactory.initDriver();
  }
	
	public void tearDown()
	{
		DriverFactory.quitDriver();
	}
	
	// 👉 Later we’ll add screenshot capture here for failures.
}
