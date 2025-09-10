package NewPackageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParametersClass {

	 WebDriver driver;

	 @Test
	 @Parameters({"URL"})
	 	public void ChromeLaunchURL(String TestURL) throws InterruptedException {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get(TestURL);
			driver.manage().window().maximize();
			Thread.sleep(5000);
		}
	 
		@Test
		@Parameters({"User","Password"})
		
		public void LoginApp(String uaseName, String passwordSet) throws InterruptedException {
			
			WebElement loginUsername =	driver.findElement(By.xpath("//input[@placeholder='Username']"));
			loginUsername.sendKeys(uaseName);
			Thread.sleep(5000);
			WebElement loginPassword =	driver.findElement(By.xpath("//input[@placeholder='Password']"));
			loginPassword.sendKeys(passwordSet);
			Thread.sleep(5000);
			WebElement ClickButton =driver.findElement(By.xpath("//button[@type='submit']"));
			ClickButton.click();
			Thread.sleep(5000);
		}

}
