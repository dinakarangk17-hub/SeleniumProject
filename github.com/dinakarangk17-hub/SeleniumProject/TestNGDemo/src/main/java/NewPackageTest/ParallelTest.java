package NewPackageTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelTest {
	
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
		public void ChromeLaunchURLTest() throws InterruptedException {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get("https://www.tutorialspoint.com/selenium/practice/browser-windows.php");
			driver.manage().window().maximize();
			Thread.sleep(5000);
		}

}
