package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TableHandling extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TableHandling tb=new TableHandling();
		tb.initializeBrowser();
		tb.verifyTable();
//		tb.closeBrowser();
	}
	
	public void verifyTable()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement entireData=driver.findElement(By.id("dtBasicExample"));
//		System.out.println(entireData.getText());
		WebElement tableHeading=driver.findElement(By.xpath("//table[@id='dtBasicExample']/thead/tr"));
//		System.out.println(tableHeading.getText());
		WebElement tableRow=driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[1]"));
//		System.out.println(tableRow.getText());
		WebElement tableColumn=driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[2]/td[3]"));
		System.out.println(tableColumn.getText());
	}

}
