package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.PageUtility;

public class PageManageDeliveryBoy {

	WebDriver driver;
	PageUtility pu=new PageUtility();
	public PageManageDeliveryBoy(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement newButtonMDB;
	public PageManageDeliveryBoy clickNewButtonMDB()
	{
		newButtonMDB.click();
		return this;
	}
	@FindBy(id="name")WebElement nameMDB;
	public PageManageDeliveryBoy enterNameMDB(String nameValue)
	{
		nameMDB.sendKeys(nameValue);
		return this;
	}
	@FindBy(id="email")WebElement emailMDB;
	public PageManageDeliveryBoy enterEmailMDB(String emailValue)
	{
		emailMDB.sendKeys(emailValue);
		return this;
	}
	@FindBy(id="phone")WebElement phoneMDB;
	public PageManageDeliveryBoy enterPhoneMDB(String phoneValue)
	{
		phoneMDB.sendKeys(phoneValue);
		return this;
	}
	@FindBy(id="username")WebElement userNameMDB;
	public PageManageDeliveryBoy enterUserNameMDB(String userNameValue)
	{
		userNameMDB.sendKeys(userNameValue);
		return this;
	}
	@FindBy(id="password")WebElement passwordMDB;
	public PageManageDeliveryBoy enterPasswordMDB(String passwordValue)
	{
		passwordMDB.sendKeys(passwordValue);
		return this;
	}
	@FindBy(xpath="//button[@type='submit']")WebElement saveButtonMDB;
	public PageManageDeliveryBoy clickSaveButtonMDB()
	{
		saveButtonMDB.click();
		return this;
	}
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement searchButtonMDB;
	public PageManageDeliveryBoy clickSearchButtonMDB()
	{
		searchButtonMDB.click();
		return this;
	}
	@FindBy(id="un")WebElement searchNameFieldMDB;
	public PageManageDeliveryBoy nameFieldMDB(String nameFieldValueMDB)
	{
		searchNameFieldMDB.sendKeys(nameFieldValueMDB);
		return this;
	}
	@FindBy(id="ut")WebElement searchEmailFieldMDB;
	public PageManageDeliveryBoy emailFieldMDB(String emailFieldValueMDB)
	{
		searchEmailFieldMDB.sendKeys(emailFieldValueMDB);
		return this;
	}
	@FindBy(id="ph")WebElement searchPhoneFieldMDB;
	public PageManageDeliveryBoy phoneFieldMDB(String phoneFieldValueMDB)
	{
		searchPhoneFieldMDB.sendKeys(phoneFieldValueMDB);
		return this;
	} 
	@FindBy(xpath="//button[@type='submit']")WebElement searchSubmitButtonMDB;
	public PageManageDeliveryBoy searchSubmitMDB()
	{
		searchSubmitButtonMDB.click();
		return this;
	} 
	@FindBy(xpath="//h4[@class='card-title' and text()='List Delivery Boy']")WebElement addAlert;
	public String verifyUserAdded()
	{
		return addAlert.getText();
	}
	@FindBy(xpath="//tbody/tr/td[text()='Xyzz']")WebElement mdbSearch;
	public void verfiyMDBsearch()
	{
		mdbSearch.isDisplayed();
	}

}
