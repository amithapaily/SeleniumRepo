package seleniumBasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FileUploadHandling extends Base
{

	public static void main(String[] args)  
	{
		FileUploadHandling fileUpload = new FileUploadHandling();
		fileUpload.initializeBrowser();
//		fileUpload.verifyFileUploadUsingSendkeys();
		try {
			fileUpload.verifyFileUploadUsingRobotClass();
		} catch (AWTException e) {
			e.printStackTrace();
		}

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
	public void verifyFileUploadUsingRobotClass() throws AWTException {

	    driver.navigate().to("https://ilovepdf.com/pdf_to_word");
	    WebElement chooseFile = driver.findElement(By.id("pickfiles"));
	    chooseFile.click();
	    // Copy complete file path
	    String filePath = "/Users/noelabraham/git/SeleniumRepo/SeleniumProjects/src/test/resources/SamplePdf.pdf";
	    StringSelection selection = new StringSelection(filePath);
	    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);// Copy the file path to the clipboard

	    Thread robotThread = new Thread(() -> {
	        try {
	            Robot r = new Robot();
	            r.setAutoDelay(300);
	            r.delay(2500); // wait for Finder dialog to appear

	            Toolkit.getDefaultToolkit().getSystemClipboard()
	                   .setContents(new StringSelection(filePath), null);

	            // Cmd+Shift+G
	            r.keyPress(KeyEvent.VK_META);
	            r.keyPress(KeyEvent.VK_SHIFT);
	            r.keyPress(KeyEvent.VK_G);
	            r.keyRelease(KeyEvent.VK_G);
	            r.keyRelease(KeyEvent.VK_SHIFT);
	            r.keyRelease(KeyEvent.VK_META);
	            r.delay(1500);

	            // Cmd+V
	            r.keyPress(KeyEvent.VK_META);
	            r.keyPress(KeyEvent.VK_V);
	            r.keyRelease(KeyEvent.VK_V);
	            r.keyRelease(KeyEvent.VK_META);
	            r.delay(1000);

	            // Enter, Enter
	            r.keyPress(KeyEvent.VK_ENTER);
	            r.keyRelease(KeyEvent.VK_ENTER);
	            r.delay(1500);
	            r.keyPress(KeyEvent.VK_ENTER);
	            r.keyRelease(KeyEvent.VK_ENTER);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    });
	    robotThread.start();

	}
}
