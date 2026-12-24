package seleniumBasics;

public class BrowserCommands extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BrowserCommands bc=new BrowserCommands();
		bc.initializeBrowser();
		bc.verifyCommands();
		bc.closeBrowser();
	}
	public void verifyCommands()
	{
		String title=driver.getTitle();
		System.out.println(title);
		String url=driver.getCurrentUrl();
		System.out.println(url);
		String handleID=driver.getWindowHandle();
		System.out.println(handleID);
		String source=driver.getPageSource();
		System.out.println(source);
	}

}
