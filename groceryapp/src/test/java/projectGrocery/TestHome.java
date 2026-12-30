package projectGrocery;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.Base;
import pages.PageHome;
import pages.PageLogin;
import utility.ExcelUtilities;

public class TestHome extends Base{
	PageHome ph;
	@Test
	public void verifyLogoutIsSuccessful() throws IOException
	{
		PageLogin pl=new PageLogin(driver);	
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar).enterPassword(passwordVar);
		ph=pl.clickLoginButton();
		
		ph.ClickAdminButton();
		pl=ph.ClickLogoutButton();
		String actualResult=pl.verifyLogoIsDisplayed();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,"Could not logout successfully");

	}

}
