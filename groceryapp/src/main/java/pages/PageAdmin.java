package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.PageUtility;

public class PageAdmin {
	WebDriver driver;
	PageUtility pu=new PageUtility();
	public PageAdmin(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	
	@FindBy(xpath="//a[text()=' New']")WebElement newButton;
	public PageAdmin clickNewButton()
	{
		newButton.click();
		return this;
	}
	@FindBy(id="username")WebElement userName;
	public PageAdmin enterUserName(String userNameValue)
	{
		userName.sendKeys(userNameValue);
		return this;
	}
	@FindBy(id="password")WebElement password;
	public PageAdmin enterPassword(String passwordValue)
	{
		password.sendKeys(passwordValue);
		return this;
	}
	@FindBy(id="user_type")WebElement userTypeDropdown;
	public PageAdmin selectUserType()
	{
		pu.selectDragDropWithVisibleText(userTypeDropdown, "Staff");
		return this;
	}
	@FindBy(xpath="//div[@class='card-footer center']//parent::button[@type='submit']")WebElement saveButton;
	public PageAdmin clickSaveButton()
	{
		saveButton.click();
		return this;
	}
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible' and @h5=contains(text(),'User Created Successfully')]")WebElement userCreated;
	public boolean verifyUserCreatedIsDisplayed()
	{
		return userCreated.isDisplayed();
	} 
	@FindBy(xpath="//a[text()=' Search']")WebElement searchButton;
	public PageAdmin clickSearchButton()
	{
		searchButton.click();
		return this;
	}
		@FindBy(id="un")WebElement searchField;
	public PageAdmin enterSearchField(String searchValue)
	{
		searchField.sendKeys(searchValue);
		return this;
	}
	@FindBy(xpath="//select[@class='form-control' and @id='ut']")WebElement searchUserTypeDropdown;
	public PageAdmin selectSearchUserType()
	{
		pu.selectDragDropWithVisibleText(searchUserTypeDropdown, "Staff");
		return this;
	}
	@FindBy(xpath="//button[@type='submit' and @name='Search']")WebElement searchSubmitButton;
	public PageAdmin clickSearchSubmitButton()
	{
		searchSubmitButton.click();
		return this;
	}
	@FindBy(xpath="//a[@class='btn btn-sm btn btn-success btncss']")WebElement verifyAddedField;
	public void clickVerifyAddedField()
	{
		verifyAddedField.isDisplayed();
	}

	}
