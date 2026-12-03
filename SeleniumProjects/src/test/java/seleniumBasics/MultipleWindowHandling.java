package seleniumBasics;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class MultipleWindowHandling extends Base 
{

	public static void main(String[] args) 
	{
		MultipleWindowHandling multipleWindow = new MultipleWindowHandling();
		multipleWindow.initializeBrowser();
		multipleWindow.verifyMultipleWindowHandling();
//		multipleWindow.closeBrowser();

	}
	public void verifyMultipleWindowHandling()
	{
		driver.navigate().to("https://demo.guru99.com/popup.php");
		String parentWindow = driver.getWindowHandle();
		WebElement clickHereLink=driver.findElement(By.linkText("Click Here"));
		clickHereLink.click();
		Set<String> handleID=driver.getWindowHandles();//to get all the window handles
		Iterator<String>iterator=handleID.iterator();//to iterate through the window handles
		while(iterator.hasNext())
			{
				String secondWindowID=iterator.next();//to get the second window handle
				if(!secondWindowID.equals(parentWindow))//to check if the window handle is not equal to parent window handle
				{
					driver.switchTo().window(secondWindowID);//to switch to the second window
					WebElement emailID=driver.findElement(By.name("emailid"));
					emailID.sendKeys("abc.12@gmail.com");
					WebElement submitButton=driver.findElement(By.name("btnLogin"));
					submitButton.click();
				}	
			}
	}

}
