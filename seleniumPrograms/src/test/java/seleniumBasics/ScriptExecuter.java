package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ScriptExecuter extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ScriptExecuter se=new ScriptExecuter();
		se.initializeBrowser();
		se.verifyJavaScript();
	//	se.closeBrowser();

	}
	
	public void verifyJavaScript()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement showMessage=driver.findElement(By.id("button-one"));
		JavascriptExecutor js =(JavascriptExecutor) driver;		//casting driver to JavascriptExecutor interface
		js.executeScript("arguments[0].click();", showMessage); //clicking on show message button using javascript
		js.executeScript("window.scrollBy(0,350)","");			//scrolling down the page (only works for vertical scrolling)
		js.executeScript("window.scrollBy(0,-50)","");
	}

}
