package PageObjectManager;

import org.openqa.selenium.WebDriver;

import BaseClass.baseclass;
import Locators.LoginPage;

public class pageobjectmanager extends baseclass{

	public pageobjectmanager(WebDriver driver) {
		this.driver=driver;
	}
	
	private LoginPage loginpage;

	public LoginPage getLoginpage() {
		
		if (loginpage==null) {
			loginpage= new LoginPage(driver);
			
		}
		return loginpage;
	}
	
	
}
