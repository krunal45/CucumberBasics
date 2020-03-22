//package com.stepDefinition;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import cucumber.api.java.en.Given;
//import cucumber.api.java.en.Then;
//import cucumber.api.java.en.When;
//import junit.framework.Assert;
//
//public class LoginStepDefinition {
//   public  WebDriver driver;
//    
//    @Given("^User is already in login page$")
//    public void user_is_in_login_page() {
//	//System.setProperty("webDriver.chrome.driver","C:\\Users\\krunal\\eclipse-workspace\\CucumberBasics\\drivers\\chromedriver.exe" );
//        System.setProperty("webdriver.chrome.driver", "C:\\Users\\krunal\\eclipse-workspace\\CucumberBasics\\drivers\\chromedriver.exe");
//	driver=new ChromeDriver();
//        driver.get("https://ui.cogmento.com/");
//    }
//    
//    
//    @When("^Title of Login page is free CRM$")
//    public void title_of_loginPage_is_freeCRM() {
//	String title=driver.getTitle();
//	Assert.assertEquals("Cogmento CRM",title);
//    }
//    
//// without using 'Examples' keyword    
////    @Then("^user enters \"(.*)\" & \"(.*)\"$")
////    public void user_enters_username_and_password(String userName,String password) {
////	driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys(userName);//input[@name="email"];
////	driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(password);
////    }
//    
//    // using 'Examples' keyword \"([^\"]*)\"
//    @Then("^user enters \"([^\\\"]*)\" & \"([^\\\"]*)\"$")
//    public void enter_username_and_password(String username,String password) {
//	driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys(username);
//	driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(password);
//    }
//    
//    @Then("^user clicks on login Button$")
//    public void user_clicks_on_login_Button() {
//	driver.findElement(By.xpath("//div[@class=\"ui fluid large blue submit button\"]")).click();
//    }
//    
//    
//    @Then("^user is on home page$")
//    public void user_is_On_Home_Page() {
//	String title=driver.getTitle();
//	Assert.assertEquals("Cogmento CRM", title);
//    }
//    
////    @Then("^User closes the browser$")
////    public void user_close_browser() {
////	driver.quit();
////    }
//    
//
//}
