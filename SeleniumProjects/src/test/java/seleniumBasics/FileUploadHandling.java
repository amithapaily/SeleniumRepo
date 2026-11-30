package seleniumBasics;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FileUploadHandling extends Base
{

	public static void main(String[] args) 
	{
		FileUploadHandling fileUpload = new FileUploadHandling();
		fileUpload.initializeBrowser();
//		fileUpload.verifyFileUploadUsingSendkeys();
		fileUpload.verifyFileUploadUsingRobotClass();
//		fileUpload.closeBrowser();

	}
	public void verifyFileUploadUsingSendkeys()
	{
		driver.navigate().to("https://demo.guru99.com/test/upload/");
		WebElement chooseFile = driver.findElement(By.id("uploadfile_0"));
		chooseFile.sendKeys("/Users/noelabraham/git/SeleniumRepo/SeleniumProjects/src/test/resources/SamplePdf.pdf");
		WebElement termsCheckbox = driver.findElement(By.id("terms"));
		termsCheckbox.click();
		WebElement submitButton = driver.findElement(By.id("submitbutton"));
		submitButton.click();
	}
	public void verifyFileUploadUsingRobotClass()
	{
		driver.navigate().to("https://ilovepdf.com/pdf_to_word");
		WebElement chooseFile = driver.findElement(By.id("pickfiles"));
		chooseFile.click();
		StringSelection strSelect = new StringSelection("/Users/noelabraham/git/SeleniumRepo/SeleniumProjects/src/test/resources/SamplePdf.pdf");//to select the file path
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelect, null);//to access system clipboard and copy the file path to clipboard
		
	}
}
