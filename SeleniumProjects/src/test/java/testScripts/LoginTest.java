package testScripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import demoProject.Base;
import pages.LoginPage;
import utilities.ExcelUtilities;

public class LoginTest extends Base 
{
	@Test
	public void verifyUserLoginWithValidCredentials() throws IOException
	{
		LoginPage loginPage=new LoginPage(driver);
		
		String usernameValue=ExcelUtilities.readStringData(0,0,"LoginPage");
		String passwordValue=ExcelUtilities.readStringData(0,1,"LoginPage");
		
		loginPage.enterUserName(usernameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();	
	}
	@Test
	public void verifyUserLoginWithInvalidCredentials() throws IOException
	{
		LoginPage loginPage=new LoginPage(driver);
		
		String usernameValue=ExcelUtilities.readStringData(1,0,"LoginPage");
		String passwordValue=ExcelUtilities.readStringData(1,1,"LoginPage");
		
		loginPage.enterUserName(usernameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
	}
	@Test
	public void verifyUserLoginWithInvalidUsernameAndValidPassword() throws IOException
	{
		LoginPage loginPage=new LoginPage(driver);
		
		String usernameValue=ExcelUtilities.readStringData(2,0,"LoginPage");
		String passwordValue=ExcelUtilities.readStringData(2,1,"LoginPage");
		
		loginPage.enterUserName(usernameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
	}
	@Test
	public void verifyUserLoginWithValidUsernameAndInvalidPassword() throws IOException
	{
		LoginPage loginPage=new LoginPage(driver);
		
		String usernameValue=ExcelUtilities.readStringData(3,0,"LoginPage");
		String passwordValue=ExcelUtilities.readStringData(3,1,"LoginPage");
		
		loginPage.enterUserName(usernameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
	}
	
}
