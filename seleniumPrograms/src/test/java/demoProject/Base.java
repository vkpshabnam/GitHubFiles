package demoProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {
	public WebDriver driver;
	
	@BeforeMethod
	public void initializeBrowser()
	{
		driver = new ChromeDriver(); 
	//	driver = new FirefoxDriver();
	//	driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com");
		driver.manage().window().maximize();
	}
	@AfterMethod
	public void closeBrowser()
	{
	//	driver.close();	       //Used to close only the current tab of the browser
	//	driver.quit();		   //Used to close all the tabs of the browser
	}

}
