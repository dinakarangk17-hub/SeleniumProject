package NewPackageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderClass {
	
	 WebDriver driver;

  @DataProvider(name = "LoginData")
	  public Object[][]GetData(){
		  return new Object[][] {
			  {"Admin","admin123"},
			  {"Admin","dmin123"},
			  {"Admin","12344"},
		  };
	  }
	@Test(dataProvider ="LoginData")
			
			public void LoginApp(String uaseName, String passwordSet) throws InterruptedException {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().window().maximize();
			Thread.sleep(5000);
			
			WebElement loginUsername =	driver.findElement(By.xpath("//input[@placeholder='Username']"));
			loginUsername.sendKeys(uaseName);
			Thread.sleep(5000);
			WebElement loginPassword =	driver.findElement(By.xpath("//input[@placeholder='Password']"));
			loginPassword.sendKeys(passwordSet);
			Thread.sleep(5000);
			WebElement ClickButton =driver.findElement(By.xpath("//button[@type='submit']"));
			ClickButton.click();
			Thread.sleep(5000);
			driver.quit();
		}
	


}
