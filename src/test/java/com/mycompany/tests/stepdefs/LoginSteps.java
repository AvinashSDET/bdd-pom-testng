package com.mycompany.tests.stepdefs;
// Stepdefination : Mapping code for feature file
import com.mycompany.framework.pages.LoginPage;

import io.cucumber.java.en.*;

public class LoginSteps
{
       private  LoginPage loginPage = new LoginPage();
       @Given("I open the login page")
       public void openLogin()
       {
    	   loginPage.open("https://rahulshettyacademy.com/locatorspractice/");
       }
       
       @When("I login with {string} and {string}")
       public void login(String user, String pass) {
           loginPage.login(user, pass);
       }

       
       @Then("I should see the dashboard")
        public void verifyDashboard()
        {
    	   System.out.println("Dashboard verification placeholder");
        }
}
