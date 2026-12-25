package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageAdmin {
	WebDriver driver;
	public PageAdmin(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath="//p[text()='Admin Users']//ancestor::div[@class='small-box bg-info']//a")WebElement moreInfoLink;
	public void clickMoreInfoLink()
	{
		moreInfoLink.click();
	}
	@FindBy(xpath="//a[text()=' New']")WebElement newButton;
	public void clickNewButton()
	{
		newButton.click();
	}
	@FindBy(id="username")WebElement userName;
	public void enterUserName(String userNameValue)
	{
		userName.sendKeys(userNameValue);
	}
	@FindBy(id="password")WebElement password;
	public void enterPassword(String passwordValue)
	{
		password.sendKeys(passwordValue);
	}
	@FindBy(id="user_type")WebElement userTypeDropdown;
	public void selectUserType()
	{
		Select s=new Select(userTypeDropdown);
		s.selectByVisibleText("Staff");
	}
	@FindBy(xpath="//div[@class='card-footer center']//parent::button[@type='submit']")WebElement saveButton;
	public void clickSaveButton()
	{
		saveButton.click();
	}
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible' and @h5=contains(text(),'User Created Successfully')]")WebElement userCreated;
	public boolean verifyUserCreatedIsDisplayed()
	{
		return userCreated.isDisplayed();
	} 
	@FindBy(xpath="//a[text()=' Search']")WebElement searchButton;
	public void clickSearchButton()
	{
		searchButton.click();
	}
		@FindBy(id="un")WebElement searchField;
	public void enterSearchField(String searchValue)
	{
		searchField.sendKeys(searchValue);
	}
	@FindBy(xpath="//select[@class='form-control' and @id='ut']")WebElement searchUserTypeDropdown;
		public void selectSearchUserType()
	{
		Select z=new Select(searchUserTypeDropdown);
		z.selectByVisibleText("Staff");
	}
	@FindBy(xpath="//button[@type='submit' and @name='Search']")WebElement searchSubmitButton;
	public void clickSearchSubmitButton()
	{
		searchSubmitButton.click();
	}
	@FindBy(xpath="//a[@class='btn btn-sm btn btn-success btncss']")WebElement verifyAddedField;
	public void clickVerifyAddedField()
	{
		verifyAddedField.isDisplayed();
	}
	@FindBy(xpath="//p[text()='Manage Delivery Boy']//ancestor::div[@class='small-box bg-info']//a")WebElement moreInfoLinkMDB;
	public void clickMoreInfoLinkMDB()
	{
		moreInfoLinkMDB.click();
	}
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement newButtonMDB;
	public void clickNewButtonMDB()
	{
		newButtonMDB.click();
	}
	@FindBy(id="name")WebElement nameMDB;
	public void enterNameMDB(String nameValue)
	{
		nameMDB.sendKeys(nameValue);
	}
	@FindBy(id="email")WebElement emailMDB;
	public void enterEmailMDB(String emailValue)
	{
		emailMDB.sendKeys(emailValue);
	}
	@FindBy(id="phone")WebElement phoneMDB;
	public void enterPhoneMDB(String phoneValue)
	{
		phoneMDB.sendKeys(phoneValue);
	}
	@FindBy(id="username")WebElement userNameMDB;
	public void enterUserNameMDB(String userNameValue)
	{
		userNameMDB.sendKeys(userNameValue);
	}
	@FindBy(id="password")WebElement passwordMDB;
	public void enterPasswordMDB(String passwordValue)
	{
		passwordMDB.sendKeys(passwordValue);
	}
	@FindBy(xpath="//button[@type='submit']")WebElement saveButtonMDB;
	public void clickSaveButtonMDB()
	{
		saveButtonMDB.click();
	}
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement searchButtonMDB;
	public void clickSearchButtonMDB()
	{
		searchButtonMDB.click();
	}
	@FindBy(id="un")WebElement searchNameFieldMDB;
	public void nameFieldMDB(String nameFieldValueMDB)
	{
		searchNameFieldMDB.sendKeys(nameFieldValueMDB);
	}
	@FindBy(id="ut")WebElement searchEmailFieldMDB;
	public void emailFieldMDB(String emailFieldValueMDB)
	{
		searchEmailFieldMDB.sendKeys(emailFieldValueMDB);
	}
	@FindBy(id="ph")WebElement searchPhoneFieldMDB;
	public void phoneFieldMDB(String phoneFieldValueMDB)
	{
		searchPhoneFieldMDB.sendKeys(phoneFieldValueMDB);
	} 
	
	
	@FindBy(xpath="//button[@type='submit']")WebElement searchSubmitButtonMDB;
	public void searchSubmitMDB()
	{
		searchSubmitButtonMDB.click();
	} 
	@FindBy(xpath="//h4[@class='card-title' and text()='List Delivery Boy']")WebElement addAlert;
	public String verifyUserAdded()
	{
		return addAlert.getText();
	}
	@FindBy(xpath="//li[@class='page-item']")WebElement mdbSearch;
	public void verfiyMDBsearch()
	{
		mdbSearch.isDisplayed();
	}
}
