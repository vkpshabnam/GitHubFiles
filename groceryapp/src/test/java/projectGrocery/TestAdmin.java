package projectGrocery;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.Base;
import pages.PageAdmin;
import pages.PageHome;
import pages.PageLogin;
import utility.ExcelUtilities;
import utility.RandomDataUtility;

public class TestAdmin extends Base{
	PageHome ph;
	PageAdmin pa;
	@Test
	public void verifyAddUser() throws IOException
	{
		PageLogin pl=new PageLogin(driver);	
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar).enterPassword(passwordVar);
		ph=pl.clickLoginButton();
		pa=ph.clickMoreInfoLinkAdmin();
		pa.clickNewButton();
	//	String userNamrValue = ExcelUtilities.readStringData(0,0,"AddData");
	//	String passwordValue = ExcelUtilities.readStringData(0,1,"AddData");
		RandomDataUtility rdu=new RandomDataUtility();
		String userNameValue=rdu.generateRandomUserName();
		String passwordValue=rdu.generateRandomPassword();
		pa.enterUserName(userNameValue);
		pa.enterPassword(passwordValue);
		pa.selectUserType();
		pa.clickSaveButton();
		boolean verifyUserCreated=pa.verifyUserCreatedIsDisplayed();	
		Assert.assertTrue(verifyUserCreated,"User Created Successfully");
	}
	@Test
	public void verifySearchUser() throws IOException 
	{
		PageLogin pl=new PageLogin(driver);
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		ph=pl.clickLoginButton();
		pa=ph.clickMoreInfoLinkAdmin();
		pa.clickSearchButton();
		String searchValue = ExcelUtilities.readStringData(0,0,"AddData");
		pa.enterSearchField(searchValue);
		pa.selectSearchUserType();
		pa.clickSearchSubmitButton();
		pa.clickVerifyAddedField();
	}

	

}
