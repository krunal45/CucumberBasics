Feature: Creating new deal
Scenario: To create new deal
Given User is already in login page
When Title of Login page is free CRM
Then user enters username & password
| krunal45@outlook.com | Test@123 | 
Then user clicks on login Button
Then user is on home page
Then user clicks on deals Link
Then user clicks on New Button
Then user enters data in deals page
| demoDeal | DemoQA |
Then user save the data