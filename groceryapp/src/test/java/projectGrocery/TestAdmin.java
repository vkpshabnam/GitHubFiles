package projectGrocery;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseClass.Base;
import pages.PageAdmin;
import pages.PageLogin;
import utility.ExcelUtilities;
import utility.RandomDataUtility;

public class TestAdmin extends Base{
	
	@Test
	public void verifyAddUser() throws IOException
	{
		PageLogin pl=new PageLogin(driver);	
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		pl.clickLoginButton();
		PageAdmin pa=new PageAdmin(driver);
		pa.clickMoreInfoLink();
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
		pl.clickLoginButton();
		PageAdmin pa=new PageAdmin(driver);
		pa.clickMoreInfoLink();
		pa.clickSearchButton();
		String searchValue = ExcelUtilities.readStringData(0,0,"AddData");
		pa.enterSearchField(searchValue);
		pa.selectSearchUserType();
		pa.clickSearchSubmitButton();
		pa.clickVerifyAddedField();
	}
	@Test
	public void verifyAddUserMDB() throws IOException 
	{
		
		PageLogin pl=new PageLogin(driver);	
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		pl.clickLoginButton();
		PageAdmin pa=new PageAdmin(driver);
		pa.clickMoreInfoLinkMDB();
		pa.clickNewButtonMDB();
		RandomDataUtility rdu=new RandomDataUtility();
		String nameValue=rdu.generateRandomUserName();
		String emailValue=rdu.generateEmail();
		String phoneValue=rdu.generatePhoneNumber();
		String UserNameValue=rdu.generateRandomUserName();
		String passwordValue=rdu.generateRandomPassword();
		pa.enterNameMDB(nameValue);
		pa.enterEmailMDB(emailValue);
		pa.enterPhoneMDB(phoneValue);
		pa.enterUserNameMDB(UserNameValue);
		pa.enterPasswordMDB(passwordValue);
		pa.clickSaveButtonMDB();
		String actualResult=pa.verifyUserAdded();
		String expectedResult="List Delivery Boy";
		Assert.assertEquals(actualResult,expectedResult,"User Added");
	}
	@Test
	public void verifySearchUserMDB() throws IOException 
	{
		PageLogin pl=new PageLogin(driver);
		String userNameVar = ExcelUtilities.readStringData(0,0,"SheetData");
		String passwordVar = ExcelUtilities.readStringData(0,1,"SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		pl.clickLoginButton();
		PageAdmin pa=new PageAdmin(driver);
		pa.clickMoreInfoLinkMDB();
		pa.clickSearchButtonMDB();
		String nameFieldValueMDB = ExcelUtilities.readStringData(0,0,"MDBdata");
		String emailFieldValueMDB =	ExcelUtilities.readStringData(0, 1, "MDBdata");
	//	String phoneFieldValueMDB = ExcelUtilities.readStringData(0, 2, "MDBdata");
		String phoneFieldValueMDB = "7854824459";
				
		pa.nameFieldMDB(nameFieldValueMDB);
		pa.emailFieldMDB(emailFieldValueMDB);
		pa.phoneFieldMDB(phoneFieldValueMDB); 
		pa.searchSubmitMDB();
		pa.verfiyMDBsearch();
	
	}
	

}
