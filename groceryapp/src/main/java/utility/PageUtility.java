package utility;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	public void selectDragDropWithValue(WebElement element, String value) 
	{
		Select object=new Select(element);
		object.selectByValue(value);
	}
	public void selectDragDropWithIndex(WebElement element, String value) 
	{
		Select object=new Select(element);
		object.selectByIndex(3);
	}
	public void selectDragDropWithVisibleText(WebElement element, String value) 
	{
		Select object=new Select(element);
		object.selectByVisibleText(value);
	}
	public void clickWithJavaScriptExecutor(WebDriver driver, WebElement element)
	{
		JavascriptExecutor js =(JavascriptExecutor) driver;		
		js.executeScript("arguments[0].click();",element);
	}
	public void scrollWithJavaScriptExecutor(WebDriver driver)
	{
		
		JavascriptExecutor js =(JavascriptExecutor) driver;		
		js.executeScript("window.scrollBy(0,350)","");			
	}
	public void verifyRightClick(WebDriver driver, WebElement element)
	{
		Actions a=new Actions(driver);
		a.contextClick(element).build().perform();
	}

	public void verifyMouseHover(WebDriver driver, WebElement element)
	{
	
		Actions a=new Actions(driver);
		a.moveToElement(element).build().perform();
	}
	public void verifyDoubleClick(WebDriver driver, WebElement element)
	{
		Actions a=new Actions(driver);
		a.doubleClick(element).build().perform();
	}
	public void verifyDragAndDrop(WebDriver driver, WebElement drag, WebElement dropBox)
	{
		Actions a=new Actions(driver);
		a.dragAndDrop(drag, dropBox).build().perform();
	}
}
