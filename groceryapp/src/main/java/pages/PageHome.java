package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageHome {
	
		
		public WebDriver driver;
		public PageHome(WebDriver driver)
		{
			this.driver = driver;
			PageFactory.initElements(driver,this);
		}
		
		@FindBy(linkText="Admin")WebElement adminButton;
		public PageHome ClickAdminButton()
		{
			adminButton.click();
			return this;
		}
		@FindBy(linkText="Logout")WebElement logoutButton;
		public PageLogin ClickLogoutButton()
		{
			logoutButton.click();
			return new PageLogin(driver);
		}
		@FindBy(xpath="//p[text()='Admin Users']//ancestor::div[@class='small-box bg-info']//a")WebElement moreInfoLinkAdmin;
		public PageAdmin clickMoreInfoLinkAdmin()
		{
			moreInfoLinkAdmin.click();
			return new PageAdmin(driver);
		}
		@FindBy(xpath="//p[text()='Manage Delivery Boy']//ancestor::div[@class='small-box bg-info']//a")WebElement moreInfoLinkMDB;
		public PageManageDeliveryBoy clickMoreInfoLinkMDB()
		{
			moreInfoLinkMDB.click();
			return new PageManageDeliveryBoy(driver);
		}
		@FindBy(xpath="//p[text()='Manage Product']//ancestor::div[@class='small-box bg-info']//a")WebElement moreInfoProducts;
		public PageManageProducts clickMoreInfoProducts()
		{
			moreInfoProducts.click();
			return new PageManageProducts(driver);
		}
		@FindBy(xpath="//p[text()='Manage Pages']//ancestor::div[@class='small-box bg-info']//a")WebElement moreInfoPages;
		public PageManagePages clickMoreInfoPages()
		{
			moreInfoPages.click();
			return new PageManagePages(driver);
		}

}
