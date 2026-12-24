package seleniumBasics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FramesHandling extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FramesHandling fh=new FramesHandling();
		fh.initializeBrowser();
		fh.verfiyFrames();
		fh.closeBrowser();
	}
	
	public void verfiyFrames()
	{
		driver.navigate().to("https://demoqa.com/frames");
		List<WebElement> frames=driver.findElements(By.tagName("iframe"));
		System.out.println("Total Frames on the page: "+frames.size());
		WebElement frame1=driver.findElement(By.id("frame1"));
		driver.switchTo().frame(frame1);
		WebElement frame1Text=driver.findElement(By.id("sampleHeading"));
		System.out.println("Text in Frame1: "+frame1Text.getText());
		driver.switchTo().defaultContent();
	}

}
