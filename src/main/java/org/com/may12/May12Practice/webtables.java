package org.com.may12.May12Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webtables {

	public static void tables() throws InterruptedException {
		
		//
		
		
		//table[@id='dataTable']/tbody/tr[2]/td[4]
		
		
		//
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Public\\Eclipse Workspace\\May12Practice\\src\\test\\resource\\Driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		
		WebElement table = driver.findElement(By.xpath("//table[@name='BookTable']"));
		
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		
		System.out.println("Total Rows are: " + rows.size());
		
		for(int i=0; i<rows.size(); i++) {
			
			WebElement row1 = rows.get(i);
			
		List<WebElement> cells = row1.findElements(By.xpath("./*"));
		
		for (WebElement cell : cells) {
			
			System.out.println(cell.getText());
			
		}
			
			
		}
		


		

	}
	
	public static void main(String[] args) throws InterruptedException {
		
		tables();
		
	}

}
