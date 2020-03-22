Feature: creating new feature file using tag feature

@SmokeTest @RegressionTest
Scenario: creating new calendar
Given user is in home Page and wants to create a calendar

@RegressionTest
Scenario: creating new contact
Given user is in home Page and wants to create a new contact

@EndtoEndTest
Scenario: creating multiple contacts
Given user is in home Page and wants to create multiple contacts

@SmokeTest @EndtoEndTest
Scenario: creating new company
Given user is in home Page and wants to create a new company

@EndtoEndTest @RegressionTest
Scenario: creating multiple companies
Given user is in home Page and wants to create multiple companies

Scenario: creating new Deal
Given user is in home Page and wants to create new deal