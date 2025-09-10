package NewPackageTest;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerClass implements ITestListener {
	
	public void onTestStart(ITestResult results) {
		System.out.println("Test onTestStart");
	}
	
	public void onTestSuccess(ITestResult results) {
		System.out.println("Test onTestSuccess");
	}
	
	public void onTestFailure(ITestResult results) {
		System.out.println("Test onTestFailure");
	}
	
	public void onTestSkipped(ITestResult results) {
		System.out.println("Test onTestSkipped");
	}
	
	public void onStart(ITestContext context) {
		System.out.println("Test ITestContext onStart");
	}
	
	public void onFinesh(ITestContext context) {
		System.out.println("Test ITestContext onFinesh");
	}
}
