package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProfilePage {

    WebDriver driver;

    JavascriptExecutor js;

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public ProfilePage(WebDriver driver) {

        this.driver = driver;

        js = (JavascriptExecutor) driver;
    }

    // =========================================
    // LOCATORS
    // =========================================

    By profileButton =

            By.xpath(
             "//button[contains(@aria-label,'Profile') "
           + "or contains(@class,'profile')]"
            );

    By editProfileButton =

            By.xpath(
             "//button[@aria-label='Edit Profile']"
            );

    By usernameField =

            By.xpath(
             "//input[@placeholder='@Ryanplayer_03']"
            );

    By displayNameField =

            By.xpath(
             "//input[@placeholder='Ryanplayer']"
            );

    By saveButton =

            By.xpath(
             "//button[normalize-space()='Save Changes']"
            );

    // =========================================
    // OPEN PROFILE
    // =========================================

    public void openProfile() throws Exception {

        Thread.sleep(3000);

        WebElement profile =

                driver.findElement(profileButton);

        js.executeScript(
                "arguments[0].click();",
                profile
        );

        System.out.println(
                "✅ PROFILE PAGE OPENED");
    }

    // =========================================
    // CLICK EDIT
    // =========================================

    public void clickEditProfile() throws Exception {

        Thread.sleep(2000);

        WebElement edit =

                driver.findElement(editProfileButton);

        js.executeScript(
                "arguments[0].click();",
                edit
        );

        System.out.println(
                "✅ EDIT PROFILE CLICKED");
    }

    // =========================================
    // CLEAR USERNAME
    // =========================================

    public void clearUsername() throws Exception {

        WebElement field =

                driver.findElement(usernameField);

        field.click();

        Thread.sleep(1000);

        field.sendKeys(
                Keys.CONTROL + "a"
        );

        field.sendKeys(Keys.DELETE);

        System.out.println(
                "✅ USERNAME CLEARED");
    }

    // =========================================
    // CLEAR DISPLAY NAME
    // =========================================

    public void clearDisplayName() throws Exception {

        WebElement field =

                driver.findElement(displayNameField);

        field.click();

        Thread.sleep(1000);

        field.sendKeys(
                Keys.CONTROL + "a"
        );

        field.sendKeys(Keys.DELETE);

        System.out.println(
                "✅ DISPLAY NAME CLEARED");
    }

    // =========================================
    // ENTER USERNAME
    // =========================================

    public void enterUsername(String username)
            throws Exception {

        WebElement field =

                driver.findElement(usernameField);

        field.click();

        Thread.sleep(500);

        field.sendKeys(username);

        System.out.println(
                "✅ USERNAME ENTERED : "
                + username);
    }

    // =========================================
    // ENTER DISPLAY NAME
    // =========================================

    public void enterDisplayName(String displayName)
            throws Exception {

        WebElement field =

                driver.findElement(displayNameField);

        field.click();

        Thread.sleep(500);

        field.sendKeys(displayName);

        System.out.println(
                "✅ DISPLAY NAME ENTERED : "
                + displayName);
    }

    // =========================================
    // SAVE PROFILE
    // =========================================

    public void saveProfile() throws Exception {

        Thread.sleep(1000);

        WebElement save =

                driver.findElement(saveButton);

        js.executeScript(
                "arguments[0].click();",
                save
        );

        System.out.println(
                "✅ SAVE BUTTON CLICKED");
    }

    // =========================================
    // GET USERNAME
    // =========================================

    public String getCurrentUsername() {

        return driver.findElement(
                usernameField
        ).getAttribute("value");
    }

    // =========================================
    // GET DISPLAY NAME
    // =========================================

    public String getCurrentDisplayName() {

        return driver.findElement(
                displayNameField
        ).getAttribute("value");
    }
}