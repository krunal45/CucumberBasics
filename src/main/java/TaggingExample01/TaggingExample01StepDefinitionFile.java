package TaggingExample01;

import cucumber.api.java.en.Given;

public class TaggingExample01StepDefinitionFile {
    @Given("^user is in login pageto enter valid credentials$")
    public void user_is_in_login_pageto_enter_valid_credentials() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
       System.out.println("user is in login page with valid credential");
    }

    @Given("^user is in login pageto enter invalid credentials$")
    public void user_is_in_login_pageto_enter_invalid_credentials() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
	System.out.println("user is in login page with invalid credential");
    }

    @Given("^user is in home Page and wants to create a calendar$")
    public void user_is_in_home_Page_and_wants_to_create_a_calendar() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("user is in home Page and wants to create a calendar");
    }

    @Given("^user is in home Page and wants to create a new contact$")
    public void user_is_in_home_Page_and_wants_to_create_a_new_contact() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("user is in home Page and wants to create a new contact");
    }

    @Given("^user is in home Page and wants to create multiple contacts$")
    public void user_is_in_home_Page_and_wants_to_create_multiple_contacts() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("user is in home Page and wants to create multiple contacts");
    }

    @Given("^user is in home Page and wants to create a new company$")
    public void user_is_in_home_Page_and_wants_to_create_a_new_company() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
       System.out.println("user is in home Page and wants to create a new company");
    }

    @Given("^user is in home Page and wants to create multiple companies$")
    public void user_is_in_home_Page_and_wants_to_create_multiple_companies() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
       System.out.println("user is in home Page and wants to create multiple companies");
    }

    @Given("^user is in home Page and wants to create new deal$")
    public void user_is_in_home_Page_and_wants_to_create_new_deal() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("user is in home Page and wants to create new deal");
    }

}
