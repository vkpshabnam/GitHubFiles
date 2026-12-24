package seleniumBasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FileUploads extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileUploads fu=new FileUploads();
		fu.initializeBrowser();
	//	fu.verifyFileUploadUsingSendKeys();
		try {
			fu.verifyFileUploadUsingRobotClass();
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	//	fu.closeBrowser();
	}
	public void verifyFileUploadUsingSendKeys()
	{
		driver.navigate().to("https://demo.guru99.com/test/upload/");
		WebElement uploadFile=driver.findElement(By.id("uploadfile_0"));
		uploadFile.sendKeys("C:\\Users\\Admin\\eclipse-workspace\\seleniumPrograms\\src\\test\\resources\\SHABNAMVKP.pdf");
		WebElement checkBox=driver.findElement(By.id("terms"));
		checkBox.click();
		WebElement SubmitButton=driver.findElement(By.id("submitbutton"));
		SubmitButton.click();	
	}
	public void verifyFileUploadUsingRobotClass() throws AWTException
	{
		driver.navigate().to("https://www.ilovepdf.com/pdf_to_word");
		WebElement uploadFile=driver.findElement(By.id("pickfiles"));
		uploadFile.click();
		StringSelection s=new StringSelection("C:\\Users\\Admin\\eclipse-workspace\\seleniumPrograms\\src\\test\\resources\\SHABNAMVKP.pdf");	//selecting the file
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);	//copying to system clipboard	
		Robot r = new Robot();
		r.delay(2500);	//milliseconds
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

}
