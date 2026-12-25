package projectGrocery;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import baseClass.Base;
import pages.PageLogin;
import utility.ExcelUtilities;

public class TestLogin extends Base {

	@Test(priority = 1, description = "The user is trying to login with valid credentials")
	public void verifyValidCredentials() throws IOException {
		PageLogin pl = new PageLogin(driver);
		String userNameVar = ExcelUtilities.readStringData(0, 0, "SheetData");
		String passwordVar = ExcelUtilities.readStringData(0, 1, "SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		pl.clickLoginButton();
		boolean dashboardValue = pl.verifyDashboardIsDisplayed();
		Assert.assertTrue(dashboardValue, "Could not login with valid credentials");

	}

	@Test(priority = 3, description = "The user is trying to login with invalid credentials", retryAnalyzer = retryMechanism.Retry.class, dataProvider = "LoginData")
	public void verifyInvalidCredentials(String userNameVar, String passwordVar) throws IOException {
		PageLogin pl = new PageLogin(driver);
		// String userNameVar = ExcelUtilities.readStringData(1,0,"SheetData");
		// String passwordVar = ExcelUtilities.readStringData(1,1,"SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		pl.clickLoginButton();
		String actualResult = pl.verifyLogoIsDisplayed();
		String expectedResult = "7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult, "Could login with invalid credentials");

	}

	@Test(priority = 4, description = "The user is trying to login with invalid username", groups = { "smoke" })
	public void verifyInvalidUserName() throws IOException {
		PageLogin pl = new PageLogin(driver);
		String userNameVar = ExcelUtilities.readStringData(2, 0, "SheetData");
		String passwordVar = ExcelUtilities.readStringData(2, 1, "SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		pl.clickLoginButton();
		String actualResult = pl.verifyLogoIsDisplayed();
		String expectedResult = "7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult, "Could login with invalid Username");

	}

	@Test(priority = 2, description = "The user is trying to login with invalid password", groups = { "smoke" })
	public void verifyInvalidPassword() throws IOException {
		PageLogin pl = new PageLogin(driver);
		String userNameVar = ExcelUtilities.readStringData(3, 0, "SheetData");
		String passwordVar = ExcelUtilities.readStringData(3, 1, "SheetData");
		pl.enterUserName(userNameVar);
		pl.enterPassword(passwordVar);
		pl.clickLoginButton();
		String actualResult = pl.verifyLogoIsDisplayed();
		String expectedResult = "7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult, "Could login with invalid password");

	}

	@DataProvider(name = "LoginData")
	public Object[][] getDataFromDataProvider() {
		return new Object[][] { new Object[] { "user", "userpassword" }, new Object[] { "username", "password" } };
	}
}
