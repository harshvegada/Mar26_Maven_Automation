package testscripts;

import constant.FilePaths;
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

    utility.PropertyOperations configProperty = new PropertyOperations(FilePaths.CONFIG_FILE_PATH);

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
        System.out.println("STEP - get all the location from location dropdown");
        Set<String> availableLocationSet = findFoodPage.getLocationsFromLocationDropdown();

        System.out.println("STEP - get number of listed restaurants");
        int totalRestaurants = findFoodPage.getCountOfListedRestaurants();
        int dbRestCount = 44;
        System.out.println(totalRestaurants);
        System.out.println("VERIFY - DB Restaurants count with actual count on UI");
        Assert.assertEquals(totalRestaurants, dbRestCount);

        System.out.println("SETP - fetch unique locations of the restaurants");
        Set<String> locationSet = findFoodPage.getUniueSetOfRestaurantsLocation();

        System.out.println("STEP - Fetch locations where no restaurants registered");
        availableLocationSet.removeAll(locationSet);
        System.out.println("No restaurants available ::: " + availableLocationSet);

        SoftAssert softAssert = new SoftAssert();
        System.out.println("VERIFY - when no restaurant location selected, it should show No restaurants.");
        for (String location : availableLocationSet) {
            findFoodPage.setLocationInDropdown(location);
            boolean flag = findFoodPage.isNoRestaurantsLabelIsDisplayed();
            softAssert.assertTrue(flag, location + ", no restaurant label was not displayed");
        }
        softAssert.assertAll();

        //       System.out.println("STEP - close doc notification");
        //       restaurantsPage.clickOnDismiss();

//        System.out.println("VERIFY - doc notification is not displayed");
//        boolean isNotificationDisplayedFlag = restaurantsPage.isDocNotificationDisplayed();
//        Assert.assertFalse(isNotificationDisplayedFlag);
    }

//    @AfterMethod
//    public void tearDown(){
//        BrowserActions.quitBrowser();
//    }
}