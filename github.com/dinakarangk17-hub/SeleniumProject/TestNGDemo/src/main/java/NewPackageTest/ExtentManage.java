package NewPackageTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtentManage {
	
private static ExtentReports extent;
	
	public static ExtentReports getInstance() {
		
		if(extent == null) {
			String ReportPath = System.getProperty("user.dir")+"/test-output/extentReport.html";

			//String ReportPath = System.getProperty("C:\\Users\\1000069117\\Downloads\\Excel Data\\ReportName.html");
			ExtentSparkReporter reporter = new ExtentSparkReporter(ReportPath);
			reporter.config().setReportName("Login Test Report"); // Report Header Name
			reporter.config().setDocumentTitle("Automation Report"); //Browser Tab Name
			
			//Attaching reporter to ExtenReports
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			
			//Adding System/Env info
			
			extent.setSystemInfo("Tester", "Dinakaran");
			extent.setSystemInfo("Environment", "QA");
		}
		return extent;
		
	}
}
