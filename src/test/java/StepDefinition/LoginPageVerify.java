package StepDefinition;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import BaseClass.baseclass;
import PageObjectManager.pageobjectmanager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

//import org.com.may12.May12Practice.browserlaunch;


//import cucumber.api.java.en.Given;



public class LoginPageVerify extends baseclass{

	
	pageobjectmanager obj= new pageobjectmanager(driver);
	


	@When("User is Launching Fashion App")
	public void user_is_launching_fashion_app() {
	     browserlaunch("Chrome");
	     
	}
	@When("User is Navigating to URL {string}")
	public void user_is_navigating_to_url(String string) {
	     navigateurl(string);
	     
	}
	@When("User is Entering Username {string}")
	public void user_is_entering_username(String string) {
		
		elementclick(obj.getLoginpage().getLoginbutton());
		sendkeys(obj.getLoginpage().getEmail(), string);
		
//	     WebElement ele1 = driver.findElement(By.xpath("//a[@class='login']"));
//	     elementclick(ele1);
         
//	     WebElement ele2 = driver.findElement(By.xpath("(//input[@data-validate='isEmail'])[2]"));
//	     sendkeys(ele2, string);
	           
	}
	
	@When("User is Entering Password {string}")
	public void user_is_entering_password(String string) {
		
		sendkeys(obj.getLoginpage().getPassword(), string);
		elementclick(obj.getLoginpage().getSubmit());
//		WebElement ele3 = driver.findElement(By.xpath("//input[@data-validate='isPasswd']"));
//	    sendkeys(ele3, string);
//	    WebElement ele4 = driver.findElement(By.xpath("(//button[@type='submit'])[3]"));
//	    elementclick(ele4);
	}
	
	
	@Then("Usr is Logged in Validating Home Page")
	public void usr_is_logged_in_validating_home_page() {
		
		
	     
		WebElement ele5 = driver.findElement(By.xpath("//span[text()='Veera Ragavan']"));
		boolean displayed = ele5.isDisplayed();
		System.out.println(displayed);
	     
	}
	
	

	@When("User Entering Username {string}")
	public void user_entering_username(String string) {
		WebElement ele1 = driver.findElement(By.xpath("//a[@class='login']"));
	     elementclick(ele1);
        
	     WebElement ele2 = driver.findElement(By.xpath("(//input[@data-validate='isEmail'])[2]"));
	     sendkeys(ele2, string);
	}
	
	

	@When("User Entering Password {string}")
	public void user_entering_password(String string) {
		WebElement ele3 = driver.findElement(By.xpath("//input[@data-validate='isPasswd']"));
	    sendkeys(ele3, string);
	    WebElement ele4 = driver.findElement(By.xpath("(//button[@type='submit'])[3]"));
	    elementclick(ele4);
	}







	
	


}
