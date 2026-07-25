package testscripts;

import constant.FilePaths;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.FindFoodPage;
import utility.PropertyOperations;

import java.util.Set;

@Epic("Location")
public class Tc1 extends TestBase {

    PropertyOperations configProperty = new PropertyOperations(FilePaths.CONFIG_FILE_PATH);

//    @BeforeMethod
//    public void setup(){
//        BrowserActions.start(configProperty.getValue("URL"));
//        LoginPage loginPage = new LoginPage();
//        loginPage.doLogin();
//    }

    @Story("Story-1: Verify the location dropdown")
    @Test
    public void locationTest() {
        FindFoodPage findFoodPage = new FindFoodPage();
        findFoodPage.waitForPageLoad();
        Allure.step("STEP - get all the location from location dropdown");
        Set<String> availableLocationSet = findFoodPage.getLocationsFromLocationDropdown();

        Allure.step("STEP - get number of listed restaurants");
        int totalRestaurants = findFoodPage.getCountOfListedRestaurants();
        int dbRestCount = 44;
        Allure.step(String.valueOf(totalRestaurants));
        Allure.step("VERIFY - DB Restaurants count with actual count on UI");
        Assert.assertEquals(totalRestaurants, dbRestCount);

        Allure.step("SETP - fetch unique locations of the restaurants");
        Set<String> locationSet = findFoodPage.getUniueSetOfRestaurantsLocation();

        Allure.step("STEP - Fetch locations where no restaurants registered");
        availableLocationSet.removeAll(locationSet);
        Allure.step("No restaurants available ::: " + availableLocationSet);

        findFoodPage.setRestaurantInDropdown("veg");
        findFoodPage.setRatingInDropdown("4");

        Assert.fail();

        SoftAssert softAssert = new SoftAssert();
        Allure.step("VERIFY - when no restaurant location selected, it should show No restaurants.");
        for (String location : availableLocationSet) {
            findFoodPage.setLocationInDropdown(location);
            boolean flag = findFoodPage.isNoRestaurantsLabelIsDisplayed();
            softAssert.assertTrue(flag, location + ", no restaurant label was not displayed");
        }
        softAssert.assertAll();

        //       Allure.step("STEP - close doc notification");
        //       restaurantsPage.clickOnDismiss();

//        Allure.step("VERIFY - doc notification is not displayed");
//        boolean isNotificationDisplayedFlag = restaurantsPage.isDocNotificationDisplayed();
//        Assert.assertFalse(isNotificationDisplayedFlag);
    }

//    @AfterMethod
//    public void tearDown(){
//        BrowserActions.quitBrowser();
//    }
}