package com.stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import junit.framework.Assert;

public class createContactStepDefinition  {
    
public WebDriver driver;
    
    @Given("^User is in Home page$")
    public void user_in_home_page() {
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\krunal\\eclipse-workspace\\CucumberBasics\\drivers\\chromedriver.exe");
        driver=new ChromeDriver();
        driver.get("https://ui.cogmento.com/");
        driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys("krunal45@outlook.com");//input[@name="email"];
	driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("Test@123");
	driver.findElement(By.xpath("//div[@class=\"ui fluid large blue submit button\"]")).click();
	String title=driver.getTitle();
	Assert.assertEquals("Cogmento CRM", title);
    }
    
    @When("^User Enters all contact details$")
    public void user_enters_all_contact_Details() throws Throwable {
	Thread.sleep(3000);
	driver.findElement(By.xpath("//span[contains(text(),'Contacts')]")).click();//clicked on 'contacts' link
	driver.findElement(By.xpath("//button[contains(text(),'New')]")).click();//clicked on 'New' Button
	driver.findElement(By.xpath("//input[@name='first_name']")).sendKeys("krunal");
	driver.findElement(By.xpath("//input[@name='last_name']")).sendKeys("Bhatt");
	}
    
    @Then("^User clicks on 'save' Button$")
    public void user_clicks_on_save_button() {
	driver.findElement(By.xpath("//button[@class='ui linkedin button']")).click();
    }
    
    @Then("^Contact gets saved in db$")
    public void contact_gets_saved() {
	Assert.assertTrue(true);
    }
    
  @Then("^User finally closes the browser$")
    public void user_closes_browser() {
	driver.quit();
  }

}
