//package com.stepDefinition;
//
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import cucumber.api.DataTable;
//import cucumber.api.java.en.Given;
//import cucumber.api.java.en.Then;
//import cucumber.api.java.en.When;
//import junit.framework.Assert;
//
//public class dealStepDefinitionFile {
//    public  WebDriver driver;
//    @Given("^User is already in login page$")
//    public void user_in_login_page(){
//	 System.setProperty("webdriver.chrome.driver", "C:\\Users\\krunal\\eclipse-workspace\\CucumberBasics\\drivers\\chromedriver.exe");
//		driver=new ChromeDriver();
//	        driver.get("https://ui.cogmento.com/");
//	        driver.manage().window().maximize();
//    }
//    
//    @When("^Title of Login page is free CRM$")
//    public void title_of_loginPage_is_freeCRM() {
//	String title=driver.getTitle();
//	Assert.assertEquals("Cogmento CRM",title);
//    }
//    
//    @Then("^user enters username & password$")
//    public void enter_username_and_password(DataTable dataref) {
//	List<List<String>> data=dataref.raw();
//	driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys(data.get(0).get(0));//username
//	driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(data.get(0).get(1));//password
//    }
//    
//    @Then("^user clicks on login Button$")
//    public void user_clicks_on_login_Button() {
//	driver.findElement(By.xpath("//div[@class=\"ui fluid large blue submit button\"]")).click();
//    }
//    
//    @Then("^user is on home page$")
//    public void user_is_On_Home_Page() throws Exception {
//	String title=driver.getTitle();
//	Assert.assertEquals("Cogmento CRM", title);
//	Thread.sleep(3000);
//    }
//    
//    @Then("^user clicks on deals Link$")
//    public void user_clicks_on_deals_Link() throws Exception  {
//        // Write code here that turns the phrase above into concrete actions
//        driver.findElement(By.xpath("//span[contains(text(),'Deals')]")).click();
//        //Thread.sleep(3000);
//    }
//    
//  //button[contains(text(),'New')]
//    
//    @Then("^user clicks on New Button$")
//    public void user_clicks_on_New_Button() throws Exception  {
//        // Write code here that turns the phrase above into concrete actions
//       driver.findElement(By.xpath("//button[contains(text(),'New')]")).click();
//       Thread.sleep(3000);
//    }
//    
//  //input[@name='title']
//  //div[@name='company']//input[@class='search']
//    
//
//@Then("^user enters data in deals page$")
//public void user_enters_data_in_deals_page(DataTable arg1) throws Exception {
//    // Write code here that turns the phrase above into concrete actions
//    List<List<String>> data=arg1.raw();
//    driver.findElement(By.xpath("//input[@name='title']")).sendKeys(data.get(0).get(0));//title
//    driver.findElement(By.xpath("//div[@name='company']//input[@class='search']")).sendKeys(data.get(0).get(1));//company
//    Thread.sleep(3000);
//}
//
//@Then("^user save the data$")
//public void user_save_data() {
//    driver.findElement(By.xpath("//button[@class='ui linkedin button']")).click();
//}
//
//
//
//    
//
//}
