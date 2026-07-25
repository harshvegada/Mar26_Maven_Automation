package testscripts;

import base.BrowserActions;
import constant.FilePaths;
import io.qameta.allure.Allure;
import org.apache.xmlbeans.impl.xb.xsdschema.All;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MyRestaurantsPage;
import utility.PropertyOperations;

import java.awt.*;

public class FileUploadTest {

    PropertyOperations configProperty = new PropertyOperations(FilePaths.CONFIG_FILE_PATH);
    MyRestaurantsPage myRestaurantsPage = new MyRestaurantsPage();

    @BeforeMethod
    public void setup() {
        BrowserActions.start(configProperty.getValue(BrowserActions.getEnv() + ".URL"));
        LoginPage loginPage = new LoginPage();
        loginPage.doLoginForOwner();
    }

    @Test
    public void uploadImageForRestaurant() throws AWTException, InterruptedException {
        String restaurantName = "Balance Brew Cafe";

        myRestaurantsPage.clickOnMyRestaurantsTab();
        Allure.step("Clicking on My Restaurants tab");

        myRestaurantsPage.rightClickOnRestaurant(restaurantName);
        Allure.step("Right clicking on the restaurant 'Balance Brew Cafe' to upload an image");


        myRestaurantsPage.clickOnUploadImage();
        Allure.step("Uploading image for the restaurant");

        myRestaurantsPage.uploadImage("H:\\batches\\mar26\\Mar26_Maven_Automation\\src\\test\\resources\\images\\image-1.jpg");
        Allure.step("Image uploaded successfully for the restaurant '" + restaurantName + "'");

        String imageDetails = myRestaurantsPage.getRestaurantImageDetails(restaurantName);
        Allure.step("Verifying the uploaded image details for the restaurant '" + restaurantName + "'");

        Assert.assertTrue(imageDetails.contains("image-1.jpg"), "Image upload failed for the restaurant '" + restaurantName + "'");
    }

    @AfterMethod
    public void tearDown() {
        BrowserActions.quitBrowser();
    }
}
