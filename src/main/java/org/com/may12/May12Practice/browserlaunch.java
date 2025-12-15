package org.com.may12.May12Practice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class browserlaunch {

	public static void browserlaunch() throws InterruptedException, IOException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Public\\Eclipse Workspace\\May12Practice\\src\\test\\resource\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.selenium.dev/");
		
		//driver.manage().timeouts().implicitlyWait(1, TimeUnit.SECONDS);
		
		driver.manage().window().maximize();
		
//		driver.navigate().back();
//		
//		driver.navigate().forward();
//		
//		driver.navigate().refresh();
		
		WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(2));
		
		
		//driver.switchTo().alert().dismiss();
		
		
		Thread.sleep(5000);
		
		WebElement selicon = driver.findElement(By.xpath("//a[@class='navbar-brand']"));
		boolean selicondis = selicon.isDisplayed();
		
		System.out.println(selicondis);
		
		//driver.close();
		
//		Select sel = new Select(selicon);
//		
//		Actions act = new Actions(driver);
//		
//		Set<String> windowHandles = driver.getWindowHandles();
//		
//		String windowHandle = driver.getWindowHandle();
//		
		TakesScreenshot ss = (TakesScreenshot) driver;
		
		String path = "C:\\Users\\Public\\Eclipse Workspace\\May12Practice\\src\\test\\resource\\TestData.png";
		
		File source = ss.getScreenshotAs(OutputType.FILE);
		
	    org.openqa.selenium.io.FileHandler.copy(source, new File(path));
	    
	    
	    WebElement aboutbtn = driver.findElement(By.cssSelector("nav-item dropdown"));
	    aboutbtn.click();
	    
		Thread.sleep(2000);
	    
		JavascriptExecutor jsc = (JavascriptExecutor) driver;
		
		jsc.executeScript("alert('Hello from JS Executor');");
		
		Thread.sleep(3000);
		
		Thread.sleep(3000);
		
		driver.switchTo().alert().accept();
		
		jsc.executeScript("window.open('https://google.com','_blank');");
		
		

	}
	
	
	public static void main(String[] args) throws InterruptedException, IOException {
		browserlaunch();
	}

}
