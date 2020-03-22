package com.stepDefinition;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import junit.framework.Assert;

public class dealMap2StepDefinitionFile {
    
    public  WebDriver driver;
  @Given("^User is already in login page$")
  public void user_in_login_page(){
	 System.setProperty("webdriver.chrome.driver", "C:\\Users\\krunal\\eclipse-workspace\\CucumberBasics\\drivers\\chromedriver.exe");
		driver=new ChromeDriver();
	        driver.get("https://ui.cogmento.com/");
	        driver.manage().window().maximize();
  }
  
  @When("^Title of Login page is free CRM$")
public void title_of_loginPage_is_freeCRM() {
	String title=driver.getTitle();
	Assert.assertEquals("Cogmento CRM",title);
}
  
  @Then("^user enters username & password$")
public void enter_username_and_password(DataTable dataref) {
	for(Map<String, String> data:dataref.asMaps(String.class, String.class)) {
	driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys(data.get("username"));//username
	driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(data.get("password"));//password
}
  }
	
	@Then("^user clicks on login Button$")
	public void user_clicks_on_login_button() {
	    
		driver.findElement(By.xpath("//div[@class=\"ui fluid large blue submit button\"]")).click();
	    }
	
	@Then("^user is on home page$")
	    public void user_is_On_Home_Page() throws Exception {
		String title=driver.getTitle();
		Assert.assertEquals("Cogmento CRM", title);
		Thread.sleep(3000);
	    }
	   
	   @Then("^user clicks on deals Link$")
	    public void user_clicks_on_deals_Link() throws Exception  {
	        // Write code here that turns the phrase above into concrete actions
	        driver.findElement(By.xpath("//span[contains(text(),'Deals')]")).click();
	       // Thread.sleep(3000);
	    }
	   
	   @Then("^user clicks on New Button$")
	    public void user_clicks_on_New_Button() throws Exception  {
	        // Write code here that turns the phrase above into concrete actions
	       driver.findElement(By.xpath("//button[contains(text(),'New')]")).click();
	       Thread.sleep(3000);
	    }
	   
	   @Then("^user enters data in deals page$")
	   public void enterData(DataTable dataref) throws Exception {
	       for(Map<String, String> data:dataref.asMaps(String.class, String.class)) {
		   
		   driver.findElement(By.xpath("//input[@name='title']")).sendKeys(data.get("Title"));//title
		    driver.findElement(By.xpath("//div[@name='company']//input[@class='search']")).sendKeys(data.get("Company"));//company
		    Thread.sleep(3000);
		    
		    driver.findElement(By.xpath("//button[@class='ui linkedin button']")).click();//click on 'save' button
		    Thread.sleep(3000);
		    driver.findElement(By.xpath("//span[contains(text(),'Deals')]")).click();//click on 'deals' link
		    Thread.sleep(3000);
		    driver.findElement(By.xpath("//button[contains(text(),'New')]")).click();//click on 'New' Button
		       Thread.sleep(3000);
		}
	       
	   }
	   
	 
	}
  




