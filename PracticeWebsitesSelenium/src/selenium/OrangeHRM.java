package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;
import org.openqa.*;

public class OrangeHRM {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "E:\\Downloads\\Selenium_tools\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //URL
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.findElement(By.name("username")).sendKeys("Admin"); //enter username
		driver.findElement(By.name("password")).sendKeys("admin123"); //enter password
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click(); //click on login
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[normalize-space()='Recruitment']")).click(); //click on Recruitment button
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("john");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[contains(text(),'John')])[2]")).click(); //click on john d)
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[contains(text(),'-- Select --')])[1]")).click(); //click on select job title
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[normalize-space()='selinium00']")).click();//select title
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Senior QA Lead']")).click();
		Thread.sleep(2000);
		driver.quit();
		
	}

}
