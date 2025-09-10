package NewPackageTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestLoginClass {
	
	WebDriver driver;
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeClass
	public void LoginApp() throws InterruptedException, EncryptedDocumentException, IOException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		extent = ExtentManage.getInstance();
	}
	
	public void logStep(ExtentTest test, String message, String screenshotName, Status status) throws IOException {
		String Path = ScreenshotClass.captureScrenshot(driver, screenshotName);
		
		try {
			
			test.log(status,message,MediaEntityBuilder.createScreenCaptureFromPath(Path).build());
		}catch (Exception e){
			test.warning("Failed to attach screenshot" +e.getMessage());
		}
	}
	
	@Test
	
	public void NavigatePage() throws InterruptedException, IOException {
		test=extent.createTest("Login applicaton");
		PageObjModelClass loginpage = new PageObjModelClass(driver);
		loginpage.Enterusername("Admin");
		logStep(test,"Entered user name", "User name screenshot",Status.PASS);
		Thread.sleep(5000);
		loginpage.EnterPassword("admin123");
		logStep(test,"Entered pasword", "Password screenshot",Status.PASS);

		Thread.sleep(5000);
		loginpage.SubmitLogin();
		
	}

	@AfterClass
	public void ReportFile() {
		
		driver.quit();
		extent.flush();
		
		
	}
}
