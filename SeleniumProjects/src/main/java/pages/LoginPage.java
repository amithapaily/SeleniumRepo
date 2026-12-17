package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	public WebDriver  driver;// global variable for driver
	
	public LoginPage(WebDriver driver)//using constructor to initialize the driver
	{
		this.driver=driver;// to initialize the driver
		PageFactory.initElements(driver,this);// to initialize the elements of the page
	}

	@FindBy(id="user-name")WebElement userName;
	public void enterUserName(String usernameValue)
	{
		userName.sendKeys(usernameValue);
	}
	
	@FindBy(id="password")WebElement password;
	public void enterPassword(String passwordValue)
	{
		password.sendKeys(passwordValue);
	}
	
	@FindBy(id="login-button")WebElement loginButton;
	public void clickLoginButton()
	{
		loginButton.click();
	}
	
}
