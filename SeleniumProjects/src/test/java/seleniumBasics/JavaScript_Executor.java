package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScript_Executor extends Base
{

	public static void main(String[] args) 
	{
		JavaScript_Executor js = new JavaScript_Executor();
		js.initializeBrowser();
		js.verifyJavaScript();
//		js.closeBrowser();

	}
	public void verifyJavaScript()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement ShowMessageBtn=driver.findElement(By.id("button-one"));
		JavascriptExecutor js = (JavascriptExecutor) driver;//Casting driver object to JavascriptExecutor interface
		js.executeScript("arguments[0].click();", ShowMessageBtn);//Clicking on Show Message button using JavaScriptExecutor
		js.executeScript("window.scrollBy(0,350)","");//Scrolling down the page by 350 pixels
		js.executeScript("window.scrollBy(0,-350)","");//Scrolling up the page by 350 pixels
	}

}
