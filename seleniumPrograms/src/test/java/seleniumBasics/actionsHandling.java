package seleniumBasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class actionsHandling extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		actionsHandling ah=new actionsHandling();
		ah.initializeBrowser();
	//	ah.verifyRightClick();
	//	ah.verifyMouseHover();
	//	ah.verifyDoubleClick();
	//	ah.verifyDragAndDrop();
		try {
			ah.verifyKeyboardActions();
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	//	ah.closeBrowser();
	}
	
	public void verifyRightClick()
	{
		WebElement others=driver.findElement(By.id("others"));
		Actions a=new Actions(driver);
		a.contextClick(others).build().perform();
	}

	public void verifyMouseHover()
	{
		WebElement others=driver.findElement(By.id("others"));
		Actions a=new Actions(driver);
		a.moveToElement(others).build().perform();
	}
	public void verifyDoubleClick()
	{
		WebElement others=driver.findElement(By.id("others"));
		Actions a=new Actions(driver);
		a.doubleClick(others).build().perform();
	}
	public void verifyDragAndDrop()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement drag=driver.findElement(By.xpath("//span[text()='Draggable n°2']"));
		WebElement dropBox=driver.findElement(By.id("mydropzone"));
		Actions a=new Actions(driver);
		a.dragAndDrop(drag, dropBox).build().perform();
	}
	public void verifyKeyboardActions() throws AWTException
	{
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_T);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_T);
	}
}
