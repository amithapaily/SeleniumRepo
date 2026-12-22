package seleniumBasics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
//import java.io.File;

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
		} catch (InterruptedException e) {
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
	public void verifyFileUploadUsingRobotClass() throws AWTException, InterruptedException 
	{
		driver.navigate().to("https://ilovepdf.com/pdf_to_word");
	    WebElement chooseFile = driver.findElement(By.id("pickfiles"));

	    String filePath = "/Users/noelabraham/git/SeleniumRepo/SeleniumProjects/src/test/resources/SamplePdf.pdf";

	    // 1. Put the path on the clipboard
	    Toolkit.getDefaultToolkit().getSystemClipboard()
	            .setContents(new StringSelection(filePath), null);

	    // 2. Run the Robot in a separate thread, so it is not blocked by click()
	    Thread robotThread = new Thread(() -> {
	        try {
	            Robot r = new Robot();
	            r.setAutoDelay(300);

	            Thread.sleep(3000);               // wait for the Finder dialog to open

	            // 3. Click inside the dialog so it gets focus (your new code)
	            r.mouseMove(700, 600);            // adjust to a point inside the dialog
	            r.mousePress(InputEvent.BUTTON1_DOWN_MASK);
	            r.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
	            Thread.sleep(500);

	            // 4. Cmd+Shift+G
	            r.keyPress(KeyEvent.VK_META);
	            r.keyPress(KeyEvent.VK_SHIFT);
	            r.keyPress(KeyEvent.VK_G);
	            r.keyRelease(KeyEvent.VK_G);
	            r.keyRelease(KeyEvent.VK_SHIFT);
	            r.keyRelease(KeyEvent.VK_META);
	            Thread.sleep(1500);

	            // 5. Cmd+V
	            r.keyPress(KeyEvent.VK_META);
	            r.keyPress(KeyEvent.VK_V);
	            r.keyRelease(KeyEvent.VK_V);
	            r.keyRelease(KeyEvent.VK_META);
	            Thread.sleep(1000);

	            // 6. Enter (go to the path), then Enter (Open)
	            r.keyPress(KeyEvent.VK_ENTER);
	            r.keyRelease(KeyEvent.VK_ENTER);
	            Thread.sleep(1500);
	            r.keyPress(KeyEvent.VK_ENTER);
	            r.keyRelease(KeyEvent.VK_ENTER);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    });
	    robotThread.start();

	    // 7. Open the dialog (this may block until the dialog closes, which is why Robot runs in its own thread)
	    chooseFile.click();

	    robotThread.join();    // wait for the Robot to finish
	}
	    
}

