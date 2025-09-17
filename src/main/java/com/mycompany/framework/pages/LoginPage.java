package com.mycompany.framework.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.mycompany.framework.drivers.DriverFactory;

public class LoginPage 
{
    private WebDriver driver= DriverFactory.getDriver();
    
       private By username=  By.id("inputUsername");
       private By password= By.name("inputPassword");
       private By loginBtn= By.xpath("//button[contains(text(),'Sign In')]");
       
       
       public void open(String url)
       {
    	   driver.get(url);
       }
       
       public void login(String user, String pass)
       {
    	   driver.findElement(username).sendKeys(user);
    	   driver.findElement(password).sendKeys(pass);
    	   driver.findElement(loginBtn).click();
       }
}
