package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ProfilePage;
import utils.ExcelUtils;

public class ProfileDataDrivenTest
        extends BaseTest {

    ProfilePage profile;

    // =========================================
    // BEFORE CLASS
    // =========================================

    @BeforeClass

    public void initialize() {

        setup();

        openWebsite(
         "https://quega-staging.ashontech.in/home"
        );

        sleep(5000);

        System.out.println(
                "👉 LOGIN MANUALLY");

        sleep(20000);

        profile =
                new ProfilePage(driver);

        System.out.println(
                "✅ PROFILE TEST STARTED");
    }

    // =========================================
    // DATA PROVIDER
    // =========================================

    @DataProvider(name = "profileData")

    public Object[][] getData()
            throws Exception {

        return ExcelUtils.getTestData(

                "D:\\Eclipse_2025\\QuestAndGamesAutomation\\src\\test\\java\\testdatas\\DataDriven.xlsx",

                "Sheet1"
        );
    }

    // =========================================
    // TEST
    // =========================================

    @Test(dataProvider = "profileData")

    public void updateProfileData(

            String username,

            String displayName)

            throws Exception {

        System.out.println(
                "\n================================");

        System.out.println(
                "USERNAME : " + username);

        System.out.println(
                "DISPLAYNAME : " + displayName);

        System.out.println(
                "================================");

        // =============================
        // OPEN PROFILE
        // =============================

        profile.openProfile();

        sleep(3000);

        // =============================
        // EDIT PROFILE
        // =============================

        profile.clickEditProfile();

        sleep(3000);

        // =============================
        // CLEAR FIELDS
        // =============================

        profile.clearUsername();

        sleep(1000);

        profile.clearDisplayName();

        sleep(1000);

        // =============================
        // ENTER NEW DATA
        // =============================

        profile.enterUsername(
                username
        );

        sleep(1000);

        profile.enterDisplayName(
                displayName
        );

        sleep(1000);

        // =============================
        // SAVE
        // =============================

        profile.saveProfile();

        sleep(5000);

        System.out.println(
                "✅ PROFILE UPDATED");

        // =============================
        // VERIFY
        // =============================

        profile.clickEditProfile();

        sleep(3000);

        String actualUsername =

                profile.getCurrentUsername();

        String actualDisplayName =

                profile.getCurrentDisplayName();

        System.out.println(
                "ACTUAL USERNAME : "
                + actualUsername);

        System.out.println(
                "ACTUAL DISPLAYNAME : "
                + actualDisplayName);

        verifyTrue(

                actualUsername.trim()
                        .equals(username),

                "USERNAME FAILED"
        );

        verifyTrue(

                actualDisplayName.trim()
                        .equals(displayName),

                "DISPLAYNAME FAILED"
        );

        System.out.println(
                "✅ VALIDATION PASSED");

        driver.navigate().back();

        sleep(3000);
    }

    // =========================================
    // AFTER CLASS
    // =========================================

    @AfterClass

    public void closeTest() {

        tearDown();
    }
}