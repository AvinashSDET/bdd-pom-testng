package com.mycompany.framework.drivers;
  //Driver Setup
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory 
{
   private static WebDriver driver;
   
     public static WebDriver getDriver()
     {
    	 return driver;
     }
     
     public static void initDriver()
     {
    	 WebDriverManager.chromedriver().clearResolutionCache().setup();
    	
    	 
    	 driver= new ChromeDriver();
    	 driver.manage().window().maximize();
     }
     
       public static void quitDriver()
       {
    	   if(driver != null)
    	   {
    		   driver.quit();
    		   driver=null;
    	   }
       }
}
