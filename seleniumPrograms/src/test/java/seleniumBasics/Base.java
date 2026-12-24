package seleniumBasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Base {
	public WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Base b= new Base();
		b.initializeBrowser();
		b.closeBrowser();
	}
	
	public void initializeBrowser()
	{
		driver = new ChromeDriver(); 
	//	driver = new FirefoxDriver();
	//	driver = new EdgeDriver();
		driver.get("https://selenium.qabible.in");
		driver.manage().window().maximize();
	}
	public void closeBrowser()
	{
	//	driver.close();	       //Used to close only the current tab of the browser
		driver.quit();		   //Used to close all the tabs of the browser
	}

	
}
