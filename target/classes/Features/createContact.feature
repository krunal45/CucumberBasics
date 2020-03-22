Feature: New Contact creation
Scenario: Creating new Contact in Free CRM
Given User is in Home page
When User Enters all contact details
Then User clicks on 'save' Button
Then Contact gets saved in db
Then User finally closes the browser