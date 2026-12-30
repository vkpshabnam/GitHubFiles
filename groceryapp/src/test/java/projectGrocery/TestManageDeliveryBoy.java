package projectGrocery;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.Base;
import pages.PageAdmin;
import pages.PageHome;
import pages.PageLogin;
import pages.PageManageDeliveryBoy;
import utility.ExcelUtilities;
import utility.RandomDataUtility;

public class TestManageDeliveryBoy extends Base{
	PageHome ph;
	PageManageDeliveryBoy pmp;
	@Test
	public void verifyAddUserMDB() throws IOException 
	{
		
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		PageLogin pl=new PageLogin(driver);
		pl.enterUserName(userNameVar).enterPassword(passwordVar);
		ph=pl.clickLoginButton();
		pmp=ph.clickMoreInfoLinkMDB();
		pmp.clickNewButtonMDB();
		RandomDataUtility rdu=new RandomDataUtility();
		String nameValue=rdu.generateRandomUserName();
		String emailValue=rdu.generateEmail();
		String phoneValue=rdu.generatePhoneNumber();
		String UserNameValue=rdu.generateRandomUserName();
		String passwordValue=rdu.generateRandomPassword();
		pmp.enterNameMDB(nameValue).enterEmailMDB(emailValue).enterPhoneMDB(phoneValue).enterUserNameMDB(UserNameValue).enterPasswordMDB(passwordValue).clickSaveButtonMDB();
		String actualResult=pmp.verifyUserAdded();
		String expectedResult="List Delivery Boy";
		Assert.assertEquals(actualResult,expectedResult,"User Added");
	}
	@Test
	public void verifySearchUserMDB() throws IOException 
	{
		PageLogin pl=new PageLogin(driver);
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar).enterPassword(passwordVar);
		ph=pl.clickLoginButton();
		pmp=ph.clickMoreInfoLinkMDB();
		pmp.clickSearchButtonMDB();
		String nameFieldValueMDB = ExcelUtilities.readStringData(0,0,"MDBdata");
		String emailFieldValueMDB =	ExcelUtilities.readStringData(0, 1, "MDBdata");
	//	String phoneFieldValueMDB = ExcelUtilities.readStringData(0, 2, "MDBdata");
		String phoneFieldValueMDB = "7854824459";
				
		pmp.nameFieldMDB(nameFieldValueMDB).emailFieldMDB(emailFieldValueMDB).phoneFieldMDB(phoneFieldValueMDB).searchSubmitMDB().verfiyMDBsearch();
	
	}

}
