package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandling extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DropDownHandling drop=new DropDownHandling();
		drop.initializeBrowser();
		drop.verifyDropDown();
	//	drop.checkBoxMethod();
	//	drop.radioBoxMethod();
	//	drop.closeBrowser();
	}
	public void verifyDropDown()
	{
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement dropDown= driver.findElement(By.id("dropdowm-menu-1"));
		Select s=new Select(dropDown);
	//	s.selectByIndex(2);
	//	s.selectByValue("sql");
		s.selectByVisibleText("Python");
	}
	
	public void checkBoxMethod()
	{
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement checkBox1= driver.findElement(By.xpath("//input[@value='option-1']"));
		checkBox1.click();
	}
	public void radioBoxMethod()
	{
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement radioBox1= driver.findElement(By.xpath("//input[@value='blue']"));
		System.out.println(radioBox1.isSelected());
		radioBox1.click();
		System.out.println(radioBox1.isSelected());
	}

}
