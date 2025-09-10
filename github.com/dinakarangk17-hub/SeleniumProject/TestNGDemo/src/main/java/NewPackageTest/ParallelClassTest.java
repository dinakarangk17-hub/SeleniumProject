package NewPackageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelClassTest {
	 WebDriver driver;

	 @Test
	 	public void ChromeLaunchURL() throws InterruptedException {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().window().maximize();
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
		public void ChromeLaunchURLTest() throws InterruptedException {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get("https://www.gmail.com");
			driver.manage().window().maximize();
			Thread.sleep(5000);
		}
}
