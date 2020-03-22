Feature: deal Map Feature 
Scenario: To create new deal using deal Map Feature 
	Given User is already in login page 
	When Title of Login page is free CRM 
	Then user enters username & password 
		| username | password |
		| krunal45@outlook.com | Test@123 | 
	Then user clicks on login Button 
	Then user is on home page 
	Then user clicks on deals Link 
	Then user clicks on New Button 
	Then user enters data in deals page 
		| Title | Company | 
		| demoDeal | DemoQA |
		| demo1Deal| Demo1QA|
		| demo2Deal| Demo2QA|
#	Then user save the data