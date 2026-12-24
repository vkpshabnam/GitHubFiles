package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	public WebDriver driver;
	public LoginPage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="user-name")WebElement userName;		//to find elements
	public void enterUserName(String UserNameVar)
	{
		userName.sendKeys(UserNameVar);
	}
	
	@FindBy(id="password")WebElement password;
	public void enterPassword(String PasswordVar)
	{
		password.sendKeys(PasswordVar);
	}
	
	@FindBy(id="login-button")WebElement loginButton;
	public void clickLoginButton()
	{
		loginButton.click();
	}
	
}
