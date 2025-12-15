package Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClass.baseclass;

public class LoginPage extends baseclass{

	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getLoginbutton() {
		return loginbutton;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getName() {
		return name;
	}

	@FindBy(xpath = "//a[@class='login']")
	private WebElement loginbutton;
	
	
	@FindBy(xpath = "(//input[@data-validate='isEmail'])[2]")
	private WebElement email;
	
	@FindBy(xpath = "//input[@data-validate='isPasswd']")
	private WebElement password;
	
	
	@FindBy(xpath = "(//button[@type='submit'])[3]")
	private WebElement submit;		
	
	@FindBy(xpath = "//span[text()='Veera Ragavan']")
	private WebElement name;	
			
	
}
