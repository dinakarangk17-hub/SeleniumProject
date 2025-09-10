package NewPackageTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestAnnotations {
	
 WebDriver driver;
 Long LogStartTime;
 Long LogEndTime;
 
 @BeforeSuite
 
 
	public void ChromeLaunchURL() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		LogStartTime = System.currentTimeMillis();
		System.out.println("Test started at (ms): " + LogStartTime);

		Thread.sleep(5000);
	}
	
	@Test
	public void LoginApp() throws InterruptedException {
		
		WebElement loginUsername =	driver.findElement(By.xpath("//input[@placeholder='Username']"));
		loginUsername.sendKeys("Admin");
		Thread.sleep(5000);
		WebElement loginPassword =	driver.findElement(By.xpath("//input[@placeholder='Password']"));
		loginPassword.sendKeys("admin123");
		Thread.sleep(5000);
		WebElement ClickButton =driver.findElement(By.xpath("//button[@type='submit']"));
		ClickButton.click();
		Thread.sleep(5000);
	}
	@Test
	public void ValidatePage() {
		
		WebElement Validate =	driver.findElement(By.xpath("//button[@class='oxd-glass-button orangehrm-upgrade-button']"));
		//String text = Validate.getText();
		 if (Validate.getText().equals("Upgrade")) {
	            System.out.println("Home page is loaded.");
	        } else {
	            System.out.println("Home page is not loaded");
	        }
	}
	@AfterSuite
	public void CloseDriver() {
		driver.quit();
		LogEndTime = System.currentTimeMillis();
		System.out.println("Test Ended at (ms): " + LogEndTime);
		Long TotalTime = LogStartTime - LogEndTime;
		System.out.println(TotalTime/1000);

	}
}
