package utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility 
{
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException 	//failedTestCase is the name of the test case which is failed
	{
		TakesScreenshot scrShot = (TakesScreenshot) driver;//casting		TakesScreenshot is an interface 
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE);		//getScreenshotAs is a method of TakesScreenshot interface which will take screenshot and store it in file format
		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date());
		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");//OutputScreenShot creates file in directory - gets the current local path of the project
		if (!f1.exists())
		{
			f1.mkdirs();		//mkdirs() checks if the file is created if not method creates the directory 
		}
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + timeStamp + ".png";	// String destination = f1.getPath() + "//" + failedTestCase + timeStamp + ".png";
		File finalDestination = new File(destination);
		FileHandler.copy(screenShot, finalDestination);		//copies the screenshot to file
	}
}
