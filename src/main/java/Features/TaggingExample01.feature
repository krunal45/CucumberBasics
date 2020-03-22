Feature: Learning tag feature

@SmokeTest 
Scenario: Logging into app with valid credentials
Given user is in login pageto enter valid credentials

@RegressionTest
Scenario: Logging with invalid credentials
Given user is in login pageto enter invalid credentials

@SmokeTest
Scenario: creating new calendar from home page
Given user is in home Page and wants to create a calendar

@SmokeTest @RegressionTest
Scenario: creating new contact from home page
Given user is in home Page and wants to create a new contact

@EndToEndTest
Scenario: creating multiple contacts from home page
Given user is in home Page and wants to create multiple contacts

@EndToEndTest @RegressionTest
Scenario: creating new company from home page
Given user is in home Page and wants to create a new company

@EndToEndTest @SmokeTest
Scenario: creating multiple companies from home page
Given user is in home Page and wants to create multiple companies

Scenario: creating new Deal from home page
Given user is in home Page and wants to create new deal

# either smoke or regrssion