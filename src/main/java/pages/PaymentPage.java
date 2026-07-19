package pages;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


/**
 * OOPS: Method overriding concept is used here to implement waitForPageLoad method in FindFoodPage class.
 * OOPS: Encapsulation concept is used here to keep the locators private and provide public methods to interact with the elements on the page.
 * OOPS: Inheritance concept is used here to extend the CommonPage class and inherit its methods and properties.
 * OOPS: Method overloading concept is used here to provide multiple methods with the same name but different parameters to interact with the elements on the page.
 */
public class PaymentPage extends CommonPage {

    private final String PAY_PLACE_ORDER_BTN = "//button[@id='pay-btn']";
    private final String TOTAL_PAYABLE = "//span[@data-testid='payment-total']";
    private final String ERROR_CAPTCHA_MSG = "//p[text()='Please confirm the captcha before paying']";
    private final String CAPTCHA_CHECKBOX = "//input[@id='pay-captcha']";
    private final String UPI_ID_ERROR_MSG = "//p[text()='UPI ID is required']";
    private final String UPI_ID_INPUT = "//input[@id='f-upi']";

    public void waitForPageLoad() {
        waitForElementVisibility(By.xpath(PAY_PLACE_ORDER_BTN));
    }

    @Step("Click on Pay & Place Order button")
    public void clickOnPayPlaceOrderBtn() {
        clickOnElement(By.xpath(PAY_PLACE_ORDER_BTN));
    }

    public String getTotalPayable() {
        String totalPayable = getTextFromElement(By.xpath(TOTAL_PAYABLE));
        Allure.step("Total payable amount is: " + totalPayable);
        return totalPayable;
    }

    @Step("Check if error captcha message is displayed")
    public boolean isErrorCaptaDisplayed() {
        return isElementDisplayed(By.xpath(ERROR_CAPTCHA_MSG));
    }

    @Step("Click on captcha checkbox")
    public void clickOnCaptaCheckbox() {
        clickOnElement(By.xpath(CAPTCHA_CHECKBOX));
    }


    @Step("Check if UPI ID error notification is displayed")
    public boolean isUPIIdErrorNotificationDisplayed() {
        return isElementDisplayed(By.xpath(UPI_ID_ERROR_MSG));
    }

    @Step("Set UPI ID to: {0}")
    public void setUPIId(String upiId) {
        setTextOnElement(By.xpath(UPI_ID_INPUT), upiId);
    }
}
