package testScripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import demoProject.Base;
import pages.LoginPage;
import utilities.ExcelUtilities;

public class TestLogin extends Base{
	
	@Test
	public void verifyLoginWithValidCredentials() throws IOException
	{
	//	WebElement userName = driver.findElement(By.id("user-name"));     since it is already defined in LoginPage.java, we can use that instead of defining it again here.
	//	userName.sendKeys("standard_user");								as we have already defined the method enterUserName() in LoginPage.java, we can use that instead of defining it again here.
	//	WebElement password = driver.findElement(By.id("password"));
	//	password.sendKeys("secret_sauce");
	//	WebElement loginButton = driver.findElement(By.id("login-button"));
	//	loginButton.click();
		
		LoginPage lp=new LoginPage(driver);
		String UserNameVar = ExcelUtilities.readStringData(0,0,"LoginData");
		String PasswordVar = ExcelUtilities.readStringData(0,1,"LoginData");
		lp.enterUserName(UserNameVar);
		lp.enterPassword(PasswordVar);
		lp.clickLoginButton();
	}
	@Test
	public void verifyLoginWithInvalidCredentials() throws IOException
	{
	/*	WebElement userName = driver.findElement(By.id("user-name"));
		userName.sendKeys("User");
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("sauce");
		WebElement loginButton = driver.findElement(By.id("login-button"));
		loginButton.click();
		*/
		LoginPage lp=new LoginPage(driver);
		String UserNameVar = ExcelUtilities.readStringData(1,0,"LoginData");
		String PasswordVar = ExcelUtilities.readStringData(1,1,"LoginData");
		lp.enterUserName(UserNameVar);
		lp.enterPassword(PasswordVar);
		lp.clickLoginButton();
	}
	@Test
	public void verifyLoginWithInvalidUserName() throws IOException
	{
	/*	WebElement userName = driver.findElement(By.id("user-name"));
		userName.sendKeys("User");
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("secret_sauce");
		WebElement loginButton = driver.findElement(By.id("login-button"));
		loginButton.click();
		*/
		LoginPage lp=new LoginPage(driver);
		String UserNameVar = ExcelUtilities.readStringData(2,0,"LoginData");
		String PasswordVar = ExcelUtilities.readStringData(2,1,"LoginData");
		lp.enterUserName(UserNameVar);
		lp.enterPassword(PasswordVar);
		lp.clickLoginButton();
	}
	@Test
	public void verifyLoginWithInvalidPassword() throws IOException
	{
	/*	WebElement userName = driver.findElement(By.id("user-name"));
		userName.sendKeys("standard_user");
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("sauce");
		WebElement loginButton = driver.findElement(By.id("login-button"));
		loginButton.click();
		*/
		LoginPage lp=new LoginPage(driver);
		String UserNameVar = ExcelUtilities.readStringData(3,0,"LoginData");
		String PasswordVar = ExcelUtilities.readStringData(3,1,"LoginData");
		lp.enterUserName(UserNameVar);
		lp.enterPassword(PasswordVar);
		lp.clickLoginButton();
	}

}
