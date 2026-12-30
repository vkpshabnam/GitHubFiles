package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.WaitUtility;

public class PageLogin {
	public WebDriver driver;
	
	WaitUtility wu=new WaitUtility();
	public PageLogin(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(name="username")WebElement userName;	
	public PageLogin enterUserName(String userNameVar)
	{
		userName.sendKeys(userNameVar);
		return this;
	}
	
	@FindBy(name="password")WebElement password;
	public PageLogin enterPassword(String passwordVar)
	{
		password.sendKeys(passwordVar);
		return this;
	}
	@FindBy(xpath="//button[@type='submit']")WebElement loginButton;
	public PageHome clickLoginButton()
	{
		wu.waitUntilElementToBeClickable(driver, loginButton);
		loginButton.click();
		return new PageHome(driver);
	}
	@FindBy(linkText="Dashboard")WebElement dashboard;
	public boolean verifyDashboardIsDisplayed()
	{
		return dashboard.isDisplayed();
	}
	@FindBy(xpath="//b[text()='7rmart supermarket']")WebElement logo;
	public String verifyLogoIsDisplayed()
	{
		return logo.getText();
	}
}
