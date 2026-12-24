package seleniumBasics;

public class NavigationCommands extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		NavigationCommands nc=new NavigationCommands();
		nc.initializeBrowser();
		nc.navigateCommand();
	//	nc.closeBrowser();
	}
	public void navigateCommand()
	{
		driver.navigate().to("https://www.amazon.in");	//to navigate from one webpage to another webpage
		driver.navigate().back();	//to navigate back to the previous webpage
		driver.navigate().forward();	//to navigate forward to the other webpage again
		driver.navigate().refresh();	//to refresh the current webpage
	}

}
