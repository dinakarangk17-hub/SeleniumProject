package NewPackageTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class LoginExcelDataPass {
	
		
	WebDriver driver;
	
	@Test
	public void LoginApp() throws InterruptedException, EncryptedDocumentException, IOException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		ExcelUtils.setExcelFile("C:\\Users\\1000069117\\Downloads\\Excel Data\\LoginData.xlsx", "Sheet1");
		int rowCount = ExcelUtils.getRowCount();
		
		for (int i =1; i< rowCount; i++){
			String userName = ExcelUtils.getCellData(i, 0);
			String passwordSet = ExcelUtils.getCellData(i, 1);
		
		
		WebElement loginUsername =	driver.findElement(By.xpath("//input[@placeholder='Username']"));
		loginUsername.sendKeys(userName);
		Thread.sleep(5000);
		WebElement loginPassword =	driver.findElement(By.xpath("//input[@placeholder='Password']"));
		loginPassword.sendKeys(passwordSet);
		Thread.sleep(5000);
		WebElement ClickButton =driver.findElement(By.xpath("//button[@type='submit']"));
		ClickButton.click();
		Thread.sleep(5000);
		}		
	}

}
