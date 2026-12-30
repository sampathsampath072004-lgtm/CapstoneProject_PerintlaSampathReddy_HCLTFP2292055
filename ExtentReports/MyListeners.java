package TestNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListeners implements ITestListener {
	
	public void onStart(ITestContext context) {
	    System.out.println("Starts before execution...");
	  }
	
	public void onTestStart(ITestResult result) {
		System.out.println("Test method started....");
	  }
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test method Passed...");
	  }
	
	public void onTestFailure(ITestResult result) {
		System.out.println("Test method failed...");
	  }
	
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test method skipped...");
	  }
	
	public void onFinish(ITestContext context) {
		System.out.println("Test case finished...");
	  }
}
