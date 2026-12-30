package projectGrocery;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.Base;
import pages.PageAdmin;
import pages.PageHome;
import pages.PageLogin;
import pages.PageManageProducts;
import utility.ExcelUtilities;


public class TestManageProducts extends Base {
	PageHome ph;
	PageManageProducts pmp;
	@Test
	public void verifyAddUser() throws IOException
	{
		PageLogin pl=new PageLogin(driver);
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar).enterPassword(passwordVar);
		ph=pl.clickLoginButton();
		pmp=ph.clickMoreInfoProducts();
		pmp.verifyNewButton();
		pmp.enterTitleBox();
		pmp.clickRadioButton();
		pmp.clickDropDown();
		pmp.enterTagValue();
		pmp.selectSubCat();
		pmp.selectGrp();
		pmp.selectPriceType();
		pmp.selectMinServes();
		pmp.enterMxmQty();
		pmp.enterServesPrice();
		pmp.enterMrp();
		pmp.enterStockAvailable();
		pmp.enterPurchasePrice();
		pmp.uncheckUnlimitedStock();
		pmp.clickSaveButton();
		boolean productAdded=pmp.verifyProductAdded();
		Assert.assertTrue(productAdded,"Product Created Successfully");
	}
	@Test
	public void verifySearchUser() throws IOException
	{
		PageLogin pl=new PageLogin(driver);
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar).enterPassword(passwordVar);
		ph=pl.clickLoginButton();
		pmp=ph.clickMoreInfoProducts();
		pmp.clickSearchButton();
		pmp.enterTitleBar();
		pmp.selectCategory();
		pmp.clickSearchFieldButton();
		String actualResult=pmp.verifySearchPage();
		String expectedResult="Veg";
		Assert.assertEquals(actualResult, expectedResult, " Found item ");
	}
}
