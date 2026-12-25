package projectGrocery;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.Base;
import pages.PageLogin;
import pages.PageLogout;
import utility.ExcelUtilities;

public class TestLogout extends Base{

	
	@Test
	public void verifyLogoutIsSuccessful() throws IOException
	{
		PageLogin pl=new PageLogin(driver);	
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		pl.clickLoginButton();
		PageLogout plo=new PageLogout(driver);
		plo.ClickAdminButton();
		plo.ClickLogoutButton();
		String actualResult=pl.verifyLogoIsDisplayed();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,"Could not logout successfully");

	}
	
	
}
