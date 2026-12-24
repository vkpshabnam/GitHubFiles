package seleniumBasics;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class MultipleWindowHandling extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultipleWindowHandling mwh=new MultipleWindowHandling();
		mwh.initializeBrowser();
		mwh.verifyMultipleWindowHandling();
	//	mwh.closeBrowser();
	}
	public void verifyMultipleWindowHandling()
	{
		driver.navigate().to("https://demo.guru99.com/popup.php");
		String parentID=driver.getWindowHandle();	//parent window ID
		WebElement clickHere=driver.findElement(By.linkText("Click Here"));
		clickHere.click();
		Set<String> handleIDs=driver.getWindowHandles();
		Iterator<String> i=handleIDs.iterator();
		while(i.hasNext())
		{
			String secondWindowID=i.next();
			if(!secondWindowID.equals(parentID))
			{
				driver.switchTo().window(secondWindowID);
				WebElement email=driver.findElement(By.name("emailid"));
				email.sendKeys("vkpshabnam@gmail.com");
				WebElement submit=driver.findElement(By.name("btnLogin"));
				submit.click();
			}
		}
	}

}
