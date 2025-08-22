 package selenium;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HDFCBank {

	public static void main(String[] args) throws InterruptedException {

		//System.setProperty("webdriver.chrome.driver", "E:\\Downloads\\Selenium_tools\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver;
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://near-me.hdfcbank.com/branch-atm-locator/"); //URL
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(2000);
		
		//Select state
		Select selectState = new Select(driver.findElement(By.id("customState")));
		List<WebElement> state = selectState.getOptions();
		
		for(WebElement e : state) {
			//System.out.println(e.getText());
			if(e.getText().equalsIgnoreCase("Maharashtra")) {
				e.click();
				System.out.println("Selected state : "+e.getText());
				break;
			}
		}
		Thread.sleep(3000);
		//Select city
		Select selectCity = new Select(driver.findElement(By.id("customCity")));
		List<WebElement> city = selectCity.getOptions();
		
		for(WebElement e : city) {
			//System.out.println(e.getText());
			if(e.getText().equalsIgnoreCase("Pune")) {
				e.click();
				System.out.println("Selected City : "+e.getText());
				break;
			}
		}
		
		//select locality
		driver.findElement(By.id("customLocality")).sendKeys("Warje");
		Thread.sleep(2000);
		
		//Select radius
		Select selectradius = new Select(driver.findElement(By.id("customRadius")));
		List<WebElement> radius = selectradius.getOptions();
		
		for(WebElement e : radius) {
			//System.out.println(e.getText());
			if(e.getText().equalsIgnoreCase("- 3 KM -")) {
				e.click();
				System.out.println("Selected City : "+e.getText());
				break;
			}
		}
		Thread.sleep(2000);
		
		//select looking for options
		driver.findElement(By.xpath("(//input[@id='amenity_category_order_types50'])[1]")).click(); //ATM
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@id='amenity_category_order_types284'])[1]")).click(); //corporate branch
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)", "");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@id='amenity_category_order_types312'])[1]")).click(); //Home loan branch
		Thread.sleep(2000);
			
		driver.findElement(By.xpath("//input[@id='amenity_service_types70']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='amenity_service_types96']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[normalize-space()='Search']")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//a[text()='Two Wheeler Loan EMI Calculator']")).click();
		Thread.sleep(2000);
		
		String url = driver.getWindowHandle();
		System.out.println("Url :"+url);
		
		driver.switchTo().window(url);
		Thread.sleep(2000);
		
		
		driver.quit();
	}

}
