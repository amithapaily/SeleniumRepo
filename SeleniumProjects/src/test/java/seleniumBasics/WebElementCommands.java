package seleniumBasics;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebElementCommands extends Base 
{

	public static void main(String[] args) 
	{
		 WebElementCommands we=new WebElementCommands();
		 we.initializeBrowser();
		 we.verifyWebElementCommands();
	   //we.closeBrowser();
	}
	
	public void verifyWebElementCommands()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		
		WebElement messageTextField= driver.findElement(By.id("single-input-field"));
		messageTextField.sendKeys("Hello World!!!");
		WebElement showMessageButton=driver.findElement(By.id("button-one"));
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));// explicit wait.
		wait.until(ExpectedConditions.elementToBeClickable(showMessageButton));//explicit wait
		
		Wait<WebDriver> fluentWait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(5)).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);//fluent wait
		fluentWait.until(ExpectedConditions.elementToBeClickable(showMessageButton));//fluent wait
		
		System.out.println(showMessageButton.isDisplayed());
		System.out.println(showMessageButton.isEnabled());
		showMessageButton.click();
		WebElement message=driver.findElement(By.id("message-one"));
		System.out.println(message.getText());
		System.out.println(message.getTagName());
		System.out.println(message.getCssValue("background-color"));
		messageTextField.clear();
	}

}
