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
	@FindBy(xpath="//p[text()='Manage Product']//ancestor::div[@class='small-box bg-info']//a")WebElement moreInfoLink;
	public void clickMoreInfoLink()
	{
		moreInfoLink.click();
	}
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement newButton;
	public void verifyNewButton()
	{
		newButton.click();
	}
	@FindBy(xpath="//input[@id='title']")WebElement titleBox;
	public void enterTitleBox()
	{
		titleBox.sendKeys("Orange");
	}
	@FindBy(xpath="//input[@value='Veg']")WebElement radioButton;
	public void clickRadioButton()
	{
		radioButton.click();
	}
	@FindBy(xpath="//select[@id='cat_id']//descendant::option[@value='3']")WebElement dropDown;
	public void clickDropDown()
	{
		dropDown.click();
	}
	@FindBy(xpath="//input[@id='tag']")WebElement tagValue;
	public void enterTagValue()
	{
		tagValue.sendKeys("Fruit");
		
	}
	@FindBy(xpath="//select[@id='sub_id']//child::option[@value='8']")WebElement subCat;
	public void selectSubCat()
	{
		subCat.click();
	}
	@FindBy(xpath="//select[@id='grp_id']//descendant::option[@value='1']")WebElement dropDownGrp;
	public void selectGrp()
	{
		dropDownGrp.click();
	}
	@FindBy(xpath="//input[@id='purpose3']")WebElement priceType;
	public void selectPriceType()
	{
		priceType.click();
	}
	@FindBy(xpath="//select[@id='s_minimum']//child::option[@value='4,sr']")WebElement minServes;
	public void selectMinServes()
	{
		minServes.click();
	}
	@FindBy(xpath="//input[@id='s_max']")WebElement mxmQty;
	public void enterMxmQty()
	{
		mxmQty.sendKeys("10");
	}
	@FindBy(xpath="//input[@id='s_price']")WebElement servesPrice;
	public void enterServesPrice()
	{
		servesPrice.sendKeys("5");
	}
	@FindBy(xpath="//input[@id='s_mrp']")WebElement mrp;
	public void enterMrp()
	{
		mrp.sendKeys("3");
	}
	@FindBy(xpath="//input[@id='s_stock']")WebElement stockAvailable;
	public void enterStockAvailable()
	{
		stockAvailable.sendKeys("50");
	}
	@FindBy(xpath="//input[@id='s_pp']")WebElement purchasePrice;
	public void enterPurchasePrice()
	{
		purchasePrice.sendKeys("9");
	}
	@FindBy(xpath="//input[@name='unlimits[]']")WebElement unlimitedStock;
	public void uncheckUnlimitedStock()
	{
		unlimitedStock.click();
	}
	@FindBy(xpath="//button[@type='submit']")WebElement clickSave;
	public void clickSaveButton()
	{
		clickSave.click();
	}
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible' and @h5=contains(text(),'Product Created Successfully')]")WebElement productAdded;
	public boolean verifyProductAdded()
	{
		return productAdded.isDisplayed();
	}
	@FindBy(xpath="//a[contains(text(),' Search')]")WebElement searchButton;
	public void clickSearchButton()
	{
		searchButton.click();
	}
	@FindBy(xpath="//input[@name='un']")WebElement titleBar;
	public void enterTitleBar()
	{
		titleBar.sendKeys("Orange");
	}
	@FindBy(xpath="//select[@id='cat_id']//child::option[@value='3']")WebElement category;
	public void selectCategory()
	{
		category.click();
	}
	@FindBy(xpath="//select[@id='sb']//child::option[@value='8']")WebElement subCategory;
	public void selectSubCategory()
	{
		subCategory.click();
	}
	@FindBy(xpath="//button[@class='btn btn-danger btn-fix' and @type='submit']")WebElement searchFieldButton;
	public void clickSearchFieldButton()
	{
		searchFieldButton.click();
	}
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[2]")WebElement searchPage;
	public String verifySearchPage()
	{
		return searchPage.getText();
	}
}
