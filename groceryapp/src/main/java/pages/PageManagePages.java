package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageManagePages {
	public WebDriver driver;
	public PageManagePages(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement newButton;
	public PageManagePages clickNewBtton()
	{
		newButton.click();
		return this;
	}
	@FindBy(xpath="//input[@id='title']")WebElement titleBox;
	public PageManagePages enterTitleBox()
	{
		titleBox.sendKeys("Qwerty");
		return this;
	}
	@FindBy(xpath="//input[@id='page']")WebElement pageName;
	public PageManagePages enterPageName()
	{
		pageName.sendKeys("Seven Mart");
		return this;
	}
	@FindBy(xpath="//button[@type='submit']")WebElement submit;
	public PageManagePages clickSubmit()
	{
		submit.click();
		return this;
	}
	public String pageUrl()
	{
		String url=driver.getCurrentUrl();
		return url;
	}
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement search;
	public PageManagePages clickSearch()
	{
		search.click();
		return this;
	}
	@FindBy(xpath="//input[@name='un']")WebElement textBox;
	public PageManagePages enterTextBox()
	{
		textBox.sendKeys("Grocery items");
		return this;
	}
	@FindBy(xpath="//button[@type='submit']")WebElement searchButton;
	public PageManagePages clickSearchButton()
	{
		searchButton.click();
		return this;
	}
	@FindBy(xpath="//tbody/tr/td[text()='Grocery items']")WebElement searchItem;
	public String searchItem()
	{
		return searchItem.getText();
	}
	
}
