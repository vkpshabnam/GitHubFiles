package seleniumBasics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AlertHandling extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AlertHandling ah=new AlertHandling();
		ah.initializeBrowser();
	//	ah.verifySimpleAlert();
	//	ah.verifyConfirmAlert();
		ah.verifyPromptAlert();
	//	ah.closeBrowser();

	}
	public void verifySimpleAlert()
	{
		driver.navigate().to("https://demoqa.com/alerts");
		WebElement simpleAlert=driver.findElement(By.id("alertButton"));
		simpleAlert.click();
		Alert a=driver.switchTo().alert();
		a.accept();
	}
	public void verifyConfirmAlert()
	{
		driver.navigate().to("https://demoqa.com/alerts");
		WebElement confirmAlert=driver.findElement(By.id("confirmButton"));
		confirmAlert.click();
		Alert a=driver.switchTo().alert();
		a.dismiss();
	}
	public void verifyPromptAlert()
	{
		driver.navigate().to("https://demoqa.com/alerts");
		WebElement promptAlert=driver.findElement(By.id("promtButton"));
		promptAlert.click();
		Alert a=driver.switchTo().alert();
		a.sendKeys("hello");
		a.accept();		
	}
}
