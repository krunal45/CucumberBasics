# DataDriven Approach without using 'Example' Keyword
#Feature: Free CRM Login feature
#Scenario: Login Test Scenario
#Given User is already in login page
#When Title of Login page is free CRM
#Then user enters "krunal45" & "Test@123"
#Then user clicks on login Button
#Then user is on home page
#Then User closes the browser
# DataDriven Approach with using 'Example' Keyword
Feature: Free CRM Login feature

Scenario Outline: Login Test Scenario
Given User is already in login page
When Title of Login page is free CRM
Then user enters "<username>" & "<password>"
Then user clicks on login Button
Then user is on home page
#Then User closes the browser

Examples: 
|         username     | password|
| krunal45@outlook.com | Test@123| 