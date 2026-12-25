package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageLogin {
	public WebDriver driver;
	
	
	public PageLogin(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(name="username")WebElement userName;	
	public void enterUserName(String userNameVar)
	{
		userName.sendKeys(userNameVar);
	}
	
	@FindBy(name="password")WebElement password;
	public void enterPassword(String passwordVar)
	{
		password.sendKeys(passwordVar);
	}
	@FindBy(xpath="//button[@type='submit']")WebElement loginButton;
	public void clickLoginButton()
	{
		loginButton.click();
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
