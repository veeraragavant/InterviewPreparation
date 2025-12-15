package BaseClass;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class baseclass {

	
	public static  WebDriver driver;
	
	public static void browserlaunch(String browname) {
		
		if (browname.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\Public\\Eclipse Workspace\\May12Practice\\chromedriver.exe");
			driver = new ChromeDriver();
			
		}
		
		else if (browname.equalsIgnoreCase("Edge")) {
			
		}
		
		
	}

	
	public static void navigateurl(String url) {
		
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
		
	}
	
	
	public static void elementclick(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	
	public static void sendkeys(WebElement element, String string) {
		try {
			element.sendKeys(string);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	
	
	
	
}
