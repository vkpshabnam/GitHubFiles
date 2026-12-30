package projectGrocery;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.Base;
import pages.PageAdmin;
import pages.PageHome;
import pages.PageLogin;
import pages.PageManagePages;
import utility.ExcelUtilities;

public class TestManagePages extends Base {
	PageManagePages pm;
	PageHome ph;
	@Test
	public void addPage() throws IOException
	{
	String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
	String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
	PageLogin pl=new PageLogin(driver);
	
	pl.enterUserName(userNameVar);
	pl.enterPassword(passwordVar);
	ph=pl.clickLoginButton();
	pm=ph.clickMoreInfoPages();
	pm.clickNewBtton();
	pm.enterTitleBox();
	pm.enterPageName();
	pm.clickSubmit();
	String actualResult=pm.pageUrl();
	String expectedResult="https://groceryapp.uniqassosiates.com/admin/page/add";
	Assert.assertEquals(actualResult,expectedResult, "Page added");
	
	}
	@Test
	public void searchPage() throws IOException
	{
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		PageLogin pl=new PageLogin(driver);
		
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		ph=pl.clickLoginButton();
		pm=ph.clickMoreInfoPages();
		pm.clickSearch();
		pm.enterTextBox();
		pm.clickSearchButton();
		String actualResult=pm.searchItem();
		String expectedResult="Grocery items";
		Assert.assertEquals(actualResult, expectedResult,"Item found");
	}
	
}
