package testscripts;

import base.BrowserActions;
import constant.FilePaths;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utility.PropertyOperations;

public class TestBase {

    PropertyOperations configProperty = new PropertyOperations(FilePaths.CONFIG_FILE_PATH);

    @BeforeMethod
    public void setup() {
        BrowserActions.start(configProperty.getValue(BrowserActions.getEnv() + ".URL"));
        LoginPage loginPage = new LoginPage();
        loginPage.doLogin();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        String methodName = result.getMethod().getMethodName();

        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("Test case failed..!");
//            Allure.addAttachment(methodName, "image/jpeg", new ByteArrayInputStream(BrowserActions.takeScreenshotForAllure()), ".jpg");
            BrowserActions.takeScreenshotForAllure(methodName);
            BrowserActions.takeScreenshot(methodName + "_failed_method");
        }

//        if (result.isSuccess()) {
//            System.out.println("Test Execution Done Properly");
//        } else {
//            System.out.println("Test Execution Closed unexpectedly");
//        }

        System.out.println("Execution Done...!");
        BrowserActions.quitBrowser();
    }
}
