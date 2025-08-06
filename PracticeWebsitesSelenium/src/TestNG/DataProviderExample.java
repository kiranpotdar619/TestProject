package TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class DataProviderExample {

	WebDriver driver;
	
	//@Listeners
	
	@Test(dataProvider="searchData")
	public void searchdataTest(String product) {
		System.out.println("Product name : "+product);
	}
	
	@DataProvider
	public Object[][] searchData() throws InterruptedException{
		
		System.setProperty("webdriver.chrome.driver", "E:\\Downloads\\Selenium_tools\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	    driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(2000);
		
		WebElement p1 = driver.findElement(By.name("field-keywords"));
		p1.sendKeys("ice");
		
		Thread.sleep(2000);
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(2000);
		
		WebElement value1 = driver.findElement(By.name("field-keywords"));
		String prod1 = value1.getAttribute("value");
		System.out.println(prod1);
		driver.navigate().back();
		
		WebElement p2 = driver.findElement(By.name("field-keywords"));
		p2.sendKeys("mobile");
		
		Thread.sleep(2900);
		
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(2000);
		

		WebElement value2 = driver.findElement(By.name("field-keywords"));
		String prod2 = value2.getAttribute("value");
		System.out.println(prod2);
		driver.navigate().back();
		
		Thread.sleep(2900);
				
		return new Object[][] {
			{prod1},{prod2}
		};
	}
	
}
