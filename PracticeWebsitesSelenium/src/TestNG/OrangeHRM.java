package TestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrangeHRM {

	WebDriver driver;
	
	@BeforeMethod
	public void setup() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Downloads\\Selenium_tools\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //URL
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.findElement(By.name("username")).sendKeys("Admin"); //enter username
		driver.findElement(By.name("password")).sendKeys("admin123"); //enter password
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click(); //click on login
		Thread.sleep(2000);
		
	}
	
	@Test
	public void Admin() throws InterruptedException {
		
		
		driver.findElement(By.xpath("//*[text()='Admin']")).click();  //Click on admin
		driver.findElement(By.xpath("//div[@class='oxd-table-filter-area']//div[2]//div[1]//div[2]//div[1]//div[1]//div[1]")).click(); //click on user role
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[normalize-space()='ESS']")).click(); //select ESS option
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("kir"); //type o keyword
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(text(),'Sanchit kiran Patil')]")).click();  //select employee
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[contains(text(),'-- Select --')]")).click(); //select status option
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[normalize-space()='Enabled']")).click();
		Thread.sleep(1000);
		
		WebElement search = driver.findElement(By.xpath("//button[normalize-space()='Search']")); //click on submit
		search.click();
		boolean b = search.isEnabled();
		System.out.println(b);
		Thread.sleep(2000);
		
		Assert.assertTrue(b, "False");
	}

	@Test
	public void Qualifications() throws InterruptedException {
		
		driver.findElement(By.xpath("//*[text()='Admin']")).click(); //click on admin
		Thread.sleep(2000);
	
		driver.findElement(By.xpath("//span[normalize-space()='Qualifications']")).click(); //click on qualifications
		driver.findElement(By.xpath("//a[normalize-space()='Skills']")).click(); //select skills option
		Thread.sleep(2000);
		int c = 0;
		
		//select skills from list
		driver.findElement(By.xpath("//div[@role='table']//div[1]//div[1]//div[1]//div[1]//div[1]//label[1]//span[1]//i[1]")).click();
		c++; //increment count after selecting
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//i[@class='oxd-icon bi-check oxd-checkbox-input-icon'])[2]")).click();
		Thread.sleep(2000);
		c++;
		
		driver.findElement(By.xpath("(//i[@class='oxd-icon bi-check oxd-checkbox-input-icon'])[3]")).click();
		c++;
		Thread.sleep(2000);
		
		WebElement e = driver.findElement(By.xpath("(//span[@class='oxd-text oxd-text--span'])[1]"));
		String s = e.getText();
		System.out.println(s);
		Assert.assertEquals(s, "(" + c + ") Records Selected");
	}
	
	
	@AfterMethod
	public void close() {
		driver.quit();
	}
	
}
