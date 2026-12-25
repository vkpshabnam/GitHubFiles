package reportGeneration;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import utility.ExtentReportUtility;
public class Listeners implements ITestListener {
	// ExtentReportUtility are configured in this Listerners class.
	ExtentTest test;
	ExtentReports extent = ExtentReportUtility.createExtentReports();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	public void onTestStart(ITestResult result) 
	{		
		ITestListener.super.onTestStart(result); 		//onTestStart executes before test case executes
		test = extent.createTest(result.getMethod().getMethodName()); 
		extentTest.set(test);
	}
	public void onTestSuccess(ITestResult result) 
	{
		ITestListener.super.onTestSuccess(result); 		//method that is invoked if the test case is passed
		extentTest.get().log(Status.PASS, "Test Passed");
	}
	public void onTestFailure (ITestResult result) 
	{
		ITestListener.super.onTestFailure(result);
		extentTest.get().log(Status.FAIL, "Test Failed"); 
		extentTest.get().fail(result.getThrowable());
		WebDriver driver = null;
		String testMethodName = result.getMethod().getMethodName();
		try 
		{
			driver= (WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		}
		catch(IllegalArgumentException e) 
		{
			e.printStackTrace();
		}
		catch(IllegalAccessException e) 
		{
			e.printStackTrace();
		}
		catch(NoSuchFieldException e)
		{
			e.printStackTrace();
		}
		catch(SecurityException e)
		{
			e.printStackTrace();			//to print the error or exception on the report
		}
		try
		{
			driver=(WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		}
		catch(Exception e)
		{
		}
	}
	public void onTestSkipped(ITestResult result) 
	{
		ITestListener.super.onTestSkipped(result);
		extentTest.get().log(Status.SKIP, "Test Skipped"); 
		String testMethodName = result.getMethod().getMethodName();
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) 
	{
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}
	public void onTestFailedwithTimeout(ITestResult result) 
	{
		ITestListener.super.onTestFailedWithTimeout(result);
	}
	public void onStart(ITestContext context) 		//executed before OnTestStart
	{
		ITestListener.super.onStart(context);
	}
	public void onFinish(ITestContext context) 
	{
		ITestListener.super.onFinish(context);
		extent.flush();					//flush is used to correctly log all the previous data fetched
	}
}