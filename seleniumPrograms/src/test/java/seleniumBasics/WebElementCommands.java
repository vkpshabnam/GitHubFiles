package seleniumBasics;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebElementCommands extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebElementCommands web=new WebElementCommands();
		web.initializeBrowser();
		web.verifyWebElementCommand();
	//	web.closeBrowser();
	}

	public void verifyWebElementCommand()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement textBox= driver.findElement(By.id("single-input-field"));
		textBox.sendKeys("Hello");
		WebElement showButton=driver.findElement(By.id("button-one"));
		WebDriverWait  w=new WebDriverWait(driver, Duration.ofSeconds(5));
		w.until(ExpectedConditions.elementToBeClickable(showButton));
		Wait<WebDriver> fw= new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(5)).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);
		fw.until(ExpectedConditions.elementToBeClickable(showButton));
		System.out.println(showButton.isDisplayed());
		System.out.println(showButton.isEnabled());
		showButton.click();
		WebElement message=driver.findElement(By.id("message-one"));
		System.out.println(message.getText());
		System.out.println(message.getTagName());
		System.out.println(showButton.getCssValue("background-color"));
		textBox.clear();
	}
	
}
