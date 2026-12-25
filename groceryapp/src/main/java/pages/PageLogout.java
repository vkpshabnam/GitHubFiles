package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageLogout {
	
	public WebDriver driver;
	public PageLogout(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText="Admin")WebElement adminButton;
	public void ClickAdminButton()
	{
		adminButton.click();
	}
	@FindBy(linkText="Logout")WebElement logoutButton;
	public void ClickLogoutButton()
	{
		logoutButton.click();
	}

}
