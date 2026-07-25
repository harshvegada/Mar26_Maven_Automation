package testscripts.standalone;

import base.BrowserActions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class FileUploadTest {

    WebDriver driver;

    @BeforeMethod
    void setup() {
        driver = BrowserActions.start("https://automationtesting.co.uk/fileupload.html");
    }

    @Test
    public void verifyFileUpload() throws AWTException, InterruptedException {
        Thread.sleep(3000);
        System.out.println("STEP - click on choose file");
        //driver.findElement(By.xpath("//input[@id='fileToUpload']")).sendKeys("D:\\\\Technocredits\\\\MAR2026\\\\sampleFile.jpeg");

        WebElement upload = driver.findElement(By.id("fileToUpload"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", upload);


        StringSelection selection = new StringSelection("D:\\Technocredits\\MAR2026\\sampleFile.jpeg");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);

    }

}
