Feature: Creating new deal using map feature
Scenario: To create new deal using map feature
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
		| test0 | company01 |
		| test1 | company02 |
	
#	1.It would be easier to know which data refers to what using column name
#   2.It is possible to create multiple data