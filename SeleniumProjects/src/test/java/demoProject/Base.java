package demoProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base 
{
	public WebDriver driver;//global variable used to access driver in other classes.

@BeforeMethod	
	public void initializeBrowser()
	{
		driver=new ChromeDriver();//to open Chrome browser
		//driver =new SafariDriver();
		//driver=new FirefoxDriver();
		driver.get("https://www.saucedemo.com");//to open the url
		driver.manage().window().maximize();//to maximize the browser window.
	}
@AfterMethod
	public void closeBrowser()
	{
		//driver.close();// to close current tab only.
		//driver.quit();//to close current browser.	
	}
}
