Feature: Login Feature

Scenario: Valid login
Given I open the login page
When I login with "rahulshettyacademy" and "rahulshettyacademy"
Then I should see the dashboard

