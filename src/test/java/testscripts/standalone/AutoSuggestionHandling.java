package testscripts.standalone;

import base.BrowserActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class AutoSuggestionHandling {


    @Test
    public void testAutoSuggestionHandling() throws InterruptedException {
        WebDriver driver = BrowserActions.start("https://www.amazon.in/");
        Thread.sleep(10000);
        driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("tv");

        Thread.sleep(10000); // Wait for suggestions to load
        //Use the method which is ExpectedConditions.numberOfElementsToBeMoreThan
        List<WebElement> list = driver.findElements(By.xpath("//div[contains(@id,'sac-suggestion-row')][@role='row']"));

        String expectedStr = "tv 43";

        for (WebElement element : list) {
            if (element.getText().equalsIgnoreCase(expectedStr)) {
                element.click();
                System.out.println("Clicked on element : " + element.getText());
                break;
            }
        }
    }


}
