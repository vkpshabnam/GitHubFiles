package baseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import utility.ScreenshotUtility;

public class Base {
	public WebDriver driver;
	Properties p;
	FileInputStream s;
	
	@BeforeMethod(alwaysRun=true) 
	@Parameters("browsers")
	public void intializeBrowser(String browser) throws IOException
	{
		p=new Properties();
		s=new FileInputStream(Constant.CONFIG_FILE);
		p.load(s);
		
		if(browser.equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver();
		} 
		driver.get(p.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	@AfterMethod(alwaysRun=true)
	public void closeBrowser(ITestResult itestresult) throws IOException 
	{
		if (itestresult.getStatus() == ITestResult.FAILURE) 	//itestresult is an interface which is used to manage the lifecycle of a test case //it provides the status of the test case whether it is pass or fail or skip				
		{
			ScreenshotUtility screenshotutility = new ScreenshotUtility();		//creating object of ScreenshotUtility class to call the method getScreenshot
			screenshotutility.getScreenshot(driver, itestresult.getName());
		}
	// driver.close();
	// driver.quit();
	}

}
