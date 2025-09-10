package NewPackageTest;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotClass {
	
	public static String captureScrenshot(WebDriver driver, String screenshotName) throws IOException {
	 String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	// String filePath = System.getProperty("C:\\Users\\1000069117\\Downloads\\Excel Data\\")+screenshotName+timeStamp+".png";
	 String filePath = System.getProperty("user.dir")+screenshotName+timeStamp+".png";

	 File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 try {
	 FileUtils.copyFile(src, new File(filePath));
	 }catch	(IOException e) {
		e.printStackTrace(); 
	 }
	 return filePath;
	}
	
	
	

}
