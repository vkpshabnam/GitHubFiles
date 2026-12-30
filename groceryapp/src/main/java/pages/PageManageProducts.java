package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageManageProducts {
	public WebDriver driver;
	
	public PageManageProducts(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement newButton;
	public PageManageProducts verifyNewButton()
	{
		newButton.click();
		return this;
	}
	@FindBy(xpath="//input[@id='title']")WebElement titleBox;
	public PageManageProducts enterTitleBox()
	{
		titleBox.sendKeys("Orange");
		return this;
	}
	@FindBy(xpath="//input[@value='Veg']")WebElement radioButton;
	public PageManageProducts clickRadioButton()
	{
		radioButton.click();
		return this;
	}
	@FindBy(xpath="//select[@id='cat_id']//descendant::option[@value='3']")WebElement dropDown;
	public PageManageProducts clickDropDown()
	{
		dropDown.click();
		return this;
	}
	@FindBy(xpath="//input[@id='tag']")WebElement tagValue;
	public PageManageProducts enterTagValue()
	{
		tagValue.sendKeys("Fruit");
		return this;
		
	}
	@FindBy(xpath="//select[@id='sub_id']//child::option[@value='8']")WebElement subCat;
	public PageManageProducts selectSubCat()
	{
		subCat.click();
		return this;
	}
	@FindBy(xpath="//select[@id='grp_id']//descendant::option[@value='1']")WebElement dropDownGrp;
	public PageManageProducts selectGrp()
	{
		dropDownGrp.click();
		return this;
	}
	@FindBy(xpath="//input[@id='purpose3']")WebElement priceType;
	public PageManageProducts selectPriceType()
	{
		priceType.click();
		return this;
	}
	@FindBy(xpath="//select[@id='s_minimum']//child::option[@value='4,sr']")WebElement minServes;
	public PageManageProducts selectMinServes()
	{
		minServes.click();
		return this;
	}
	@FindBy(xpath="//input[@id='s_max']")WebElement mxmQty;
	public PageManageProducts enterMxmQty()
	{
		mxmQty.sendKeys("10");
		return this;
	}
	@FindBy(xpath="//input[@id='s_price']")WebElement servesPrice;
	public PageManageProducts enterServesPrice()
	{
		servesPrice.sendKeys("5");
		return this;
	}
	@FindBy(xpath="//input[@id='s_mrp']")WebElement mrp;
	public PageManageProducts enterMrp()
	{
		mrp.sendKeys("3");
		return this;
	}
	@FindBy(xpath="//input[@id='s_stock']")WebElement stockAvailable;
	public PageManageProducts enterStockAvailable()
	{
		stockAvailable.sendKeys("50");
		return this;
	}
	@FindBy(xpath="//input[@id='s_pp']")WebElement purchasePrice;
	public PageManageProducts enterPurchasePrice()
	{
		purchasePrice.sendKeys("9");
		return this;
	}
	@FindBy(xpath="//input[@name='unlimits[]']")WebElement unlimitedStock;
	public PageManageProducts uncheckUnlimitedStock()
	{
		unlimitedStock.click();
		return this;
	}
	@FindBy(xpath="//button[@type='submit']")WebElement clickSave;
	public PageManageProducts clickSaveButton()
	{
		clickSave.click();
		return this;
	}
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible' and @h5=contains(text(),'Product Created Successfully')]")WebElement productAdded;
	public boolean verifyProductAdded()
	{
		return productAdded.isDisplayed();
	}
	@FindBy(xpath="//a[contains(text(),' Search')]")WebElement searchButton;
	public PageManageProducts clickSearchButton()
	{
		searchButton.click();
		return this;
	}
	@FindBy(xpath="//input[@name='un']")WebElement titleBar;
	public PageManageProducts enterTitleBar()
	{
		titleBar.sendKeys("Orange");
		return this;
	}
	@FindBy(xpath="//select[@id='cat_id']//child::option[@value='3']")WebElement category;
	public PageManageProducts selectCategory()
	{
		category.click();
		return this;
	}
	@FindBy(xpath="//select[@id='sb']//child::option[@value='8']")WebElement subCategory;
	public PageManageProducts selectSubCategory()
	{
		subCategory.click();
		return this;
	}
	@FindBy(xpath="//button[@class='btn btn-danger btn-fix' and @type='submit']")WebElement searchFieldButton;
	public PageManageProducts clickSearchFieldButton()
	{
		searchFieldButton.click();
		return this;
	}
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[2]")WebElement searchPage;
	public String verifySearchPage()
	{
		return searchPage.getText();
	}
}
