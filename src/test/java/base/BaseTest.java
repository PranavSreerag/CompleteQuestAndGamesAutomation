package base;

import java.io.File;
import java.time.Duration;
import java.util.Set;




import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;





import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    // =====================================
    // GLOBAL VARIABLES
    // =====================================

    public static WebDriver driver;

    public WebDriverWait wait;

    // =====================================
    // SETUP DRIVER
    // =====================================

    public void setup() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options =
                new ChromeOptions();

        // =================================
        // SAVE SESSION / AUTO LOGIN
        // =================================

        options.addArguments(
                "user-data-dir=C:/QuestProfile");

        driver = new ChromeDriver(options);

        // =================================
        // MOBILE SCREEN SIZE
        // =================================

        driver.manage().window()
                .setSize(new Dimension(390, 844));

        // =================================
        // IMPLICIT WAIT
        // =================================

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        // =================================
        // EXPLICIT WAIT
        // =================================

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20));

        System.out.println(
                "✅ Driver Setup Completed");
    }

    // =====================================
    // OPEN WEBSITE
    // =====================================

    public void openWebsite(String url) {

        driver.get(url);

        System.out.println(
                "🌐 Opened Website: " + url);
    }

    // =====================================
    // CLICK
    // =====================================

    public void click(By locator) { 

        waitForElement(locator);

        driver.findElement(locator).click();
    }
    
    
    
 // =========================================
 // CLICK USING TEXT
 // =========================================

 public void clickText(String text) {

     WebElement element =

             waitForClickable(
              By.xpath(
               "//*[contains(text(),'"
               + text +
               "')]"
              )
             );

     scrollIntoView(element);

     sleep(500);

     jsClick(element);

     System.out.println(
             "✅ Clicked : " + text);
 }
    
    
    
    
    
    
    
    
 // =====================================
 // SAVE SESSION COOKIES
 // =====================================

 public void saveSession() {

     try {

         // CREATE SESSION FOLDER
         File folder = new File("session");

         if (!folder.exists()) {

             folder.mkdir();
         }

         // COOKIE FILE
         File file =
                 new File("session/cookies.data");

         FileWriter writer =
                 new FileWriter(file);

         // GET COOKIES
         Set<Cookie> cookies =
                 driver.manage().getCookies();

         System.out.println(
                 "🍪 Total Cookies Found: "
                 + cookies.size());

         // WRITE COOKIES
         for (Cookie cookie : cookies) {

             writer.write(
                     cookie.getName() + ";" +
                     cookie.getValue() + ";" +
                     cookie.getDomain() + ";" +
                     cookie.getPath() + ";" +
                     cookie.getExpiry() + ";" +
                     cookie.isSecure()
                     + "\n"
             );
         }

         writer.close();

         System.out.println(
                 "✅ Session Saved Successfully");

         System.out.println(
                 "📁 File Location: "
                 + file.getAbsolutePath());
     }

     catch (Exception e) {

         e.printStackTrace();
     }
 }
    
    
    
 
 
//=====================================
//LOAD SESSION COOKIES
//=====================================

public void loadSession() {

  try {

      File file =
              new File("session/cookies.data");

      if (!file.exists()) {

          System.out.println(
                  "❌ No session file found");

          return;
      }

      BufferedReader reader =
              new BufferedReader(
                      new FileReader(file));

      String line;

      while ((line = reader.readLine())
              != null) {

          String[] data =
                  line.split(";");

          Cookie cookie =
                  new Cookie(
                          data[0],
                          data[1],
                          data[2],
                          data[3],
                          null
                  );

          driver.manage()
                  .addCookie(cookie);
      }

      reader.close();

      System.out.println(
              "✅ Session Loaded Successfully");
  }

  catch (Exception e) {

      e.printStackTrace();
  }
}
 
 
 
 
 
 
 
    
    
    
    

    // =====================================
    // TYPE TEXT
    // =====================================

    public void type(By locator,
                     String text) {

        waitForElement(locator);

        driver.findElement(locator).clear();

        driver.findElement(locator)
                .sendKeys(text);
    }

    // =====================================
    // GET TEXT
    // =====================================

    public String getText(By locator) {

        waitForElement(locator);

        String text =
                driver.findElement(locator)
                        .getText();

        System.out.println(
                "📄 Text Found: " + text);

        return text;
    }

    // =====================================
    // STORE VALUE
    // =====================================

    public String storeValue(By locator) {

        String value = getText(locator);

        System.out.println(
                "✅ Stored Value: " + value);

        return value;
    }

    // =====================================
    // ASSERT VALUES
    // =====================================

    public void assertValues(String actual,
                             String expected) {

        Assert.assertEquals(actual, expected);

        System.out.println(
                "✅ Assertion Passed");
    }

    // =====================================
    // WAIT FOR ELEMENT
    // =====================================

    public void waitForElement(By locator) {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(locator));
    }

    // =====================================
    // WAIT FOR URL CONTAINS
    // =====================================

    public void waitForURLContains(
            String value) {

        wait.until(
                ExpectedConditions
                        .urlContains(value));
    }

    // =====================================
    // SCROLL DOWN
    // =====================================

    public void scrollDown() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "window.scrollBy(0,700)");

        System.out.println(
                "⬇️ Scrolled Down");
    }

    // =====================================
    // SCROLL UP
    // =====================================

    public void scrollUp() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "window.scrollBy(0,-700)");

        System.out.println(
                "⬆️ Scrolled Up");
    }

    // =====================================
    // SCROLL INTO VIEW
    // =====================================

    public void scrollIntoView(
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                element);
    }

    // =====================================
    // JAVASCRIPT CLICK
    // =====================================

    public void jsClick(
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                element);
    }

    // =====================================
    // SLEEP
    // =====================================

    public void sleep(int time) {

        try {

            Thread.sleep(time);

        }

        catch (Exception e) {

            e.printStackTrace();
        }
    }

    // =====================================
    // REFRESH PAGE
    // =====================================

    public void refreshPage() {

        driver.navigate().refresh();

        System.out.println(
                "🔄 Page Refreshed");
    }

    // =====================================
    // NAVIGATE BACK
    // =====================================

    public void navigateBack() {

        driver.navigate().back();

        System.out.println(
                "⬅️ Navigated Back");
    }

    // =====================================
    // HANDLE NEW WINDOW
    // =====================================

    public void switchToNewWindow() {

        String parent =
                driver.getWindowHandle();

        Set<String> windows =
                driver.getWindowHandles();

        for (String window : windows) {

            if (!window.equals(parent)) {

                driver.switchTo()
                        .window(window);

                System.out.println(
                        "🪟 Switched To New Window");
            }
        }
    }

    // =====================================
    // CLOSE CURRENT WINDOW
    // =====================================

    public void closeCurrentWindow() {

        driver.close();

        System.out.println(
                "❌ Current Window Closed");
    }

    // =====================================
    // TAKE SCREENSHOT
    // =====================================

    public void takeScreenshot(
            String screenshotName)
            throws Exception {

        File src =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(
                                OutputType.FILE);

        File dest =
                new File(
                        "screenshots/"
                        + screenshotName
                        + ".png");

        org.apache.commons.io.FileUtils
                .copyFile(src, dest);

        System.out.println(
                "📸 Screenshot Saved");
    }

    // =====================================
    // DRAG AND DROP
    // =====================================

    public void dragElement(
            WebElement element,
            int x,
            int y) {

        Actions action =
                new Actions(driver);

        action.dragAndDropBy(
                element,
                x,
                y).perform();
    }

    // =====================================
    // PRESS KEY
    // =====================================

    public void pressKey(
            WebElement element,
            CharSequence key) {

        element.sendKeys(key);
    }

    // =====================================
    // GET CURRENT URL
    // =====================================

    public String getCurrentURL() {

        String url =
                driver.getCurrentUrl();

        System.out.println(
                "🌐 Current URL: " + url);

        return url;
    }

    // =====================================
    // GET PAGE TITLE
    // =====================================

    public String getPageTitle() {

        String title =
                driver.getTitle();

        System.out.println(
                "📄 Page Title: " + title);

        return title;
    }

    // =====================================
    // PROFILE TIME VALIDATION
    // =====================================

    public void validateTime(
            String beforeTime,
            String afterTime) {

        Assert.assertNotEquals(
                beforeTime,
                afterTime);

        System.out.println(
                "✅ Time Updated Correctly");
    }

    // =====================================
    // PROFILE XP VALIDATION
    // =====================================

    public void validateXP(
            int beforeXP,
            int afterXP) {

        Assert.assertTrue(
                afterXP > beforeXP);

        System.out.println(
                "✅ XP Updated Correctly");
    }
    
    
    
 // =====================================
 // WAIT FOR PRESENCE
 // =====================================

 public WebElement waitForPresence(
         By locator) {

     return wait.until(
             ExpectedConditions
                     .presenceOfElementLocated(locator));
 }
    
    
//=========================================
 // PARSE XP / SCORE
 // =========================================

 public int parseScore(
         String text) {

     text =
             text.replaceAll("[^0-9]", "");

     if (text.isEmpty()) {

         return 0;
     }

     return Integer.parseInt(text);
 }
 
 
 //===================================================
 // PARSE GAME SCORE
 //===================================================
 
 public int parseGameScore(
	        String scoreText) {

	    try {

	        // REMOVE "+"
	        scoreText =
	                scoreText.replace("+", "");

	        // REMOVE ".00"
	        scoreText =
	                scoreText.replace(".00", "");

	        // CONVERT TO INTEGER
	        return Integer.parseInt(scoreText);

	    }

	    catch (Exception e) {

	        System.out.println(
	                "❌ Could Not Parse Score");

	        return 0;
	    }
	}
 
 
 
 
//=========================================
//WAIT FOR CLICKABLE
//=========================================

public WebElement waitForClickable(
      By locator) {

  return wait.until(
          ExpectedConditions
                  .elementToBeClickable(
                          locator
                  )
  );
}



// =========================================
// PARSE TIME TO MINUTES
// =========================================

public int parseTimeToMinutes(
        String timeText) {

    int totalMinutes = 0;

    timeText =
            timeText.toLowerCase();

    // HOURS

    if (timeText.contains("h")) {

        String hours =
                timeText.split("h")[0]
                        .replaceAll("[^0-9]", "");

        if (!hours.isEmpty()) {

            totalMinutes +=
                    Integer.parseInt(hours) * 60;
        }
    }

    // MINUTES

    if (timeText.contains("m")) {

        String minutePart =
                timeText.substring(
                        timeText.lastIndexOf(" ")
                ).replaceAll("[^0-9]", "");

        if (!minutePart.isEmpty()) {

            totalMinutes +=
                    Integer.parseInt(minutePart);
        }
    }

    return totalMinutes;
}



//=========================================
//GAME TIMER VARIABLES
//=========================================

public long gameStartTime;

public long gameEndTime;

public long gameDuration;


//=========================================
//START GAME TIMER
//=========================================

public void startGameTimer() {

 gameStartTime =
         System.currentTimeMillis();

 System.out.println(
         "⏱️ Game Timer Started");
}


//=========================================
//STOP GAME TIMER
//=========================================

public void stopGameTimer() {

 gameEndTime =
         System.currentTimeMillis();

 gameDuration =
         gameEndTime - gameStartTime;

 System.out.println(
         "⏱️ Game Timer Stopped");
}



// =========================================
// PRINT GAME DURATION
// =========================================

public void printGameDuration(
        String gameName) {

    long seconds =
            gameDuration / 1000;

    long minutes =
            seconds / 60;

    long remainingSeconds =
            seconds % 60;

    System.out.println(
            "🎮 " + gameName
            + " Duration: "
            + minutes + "m "
            + remainingSeconds + "s"
    );
}




//=========================================
//CLOSE BROWSER / TEARDOWN
//=========================================

public void tearDown() {

 try {

     if (driver != null) {

         driver.quit();

         System.out.println(
                 "🛑 Browser Closed Successfully");
     }

 } catch (Exception e) {

     System.out.println(
             "❌ Error While Closing Browser");

     e.printStackTrace();
 }
}


//=========================================
//WAIT FOR VISIBILITY
//=========================================

public WebElement waitForVisibility(By locator) {

 return wait.until(

         ExpectedConditions
                 .visibilityOfElementLocated(locator)
 );
}












//=========================================
//VERIFY TRUE ASSERTION
//=========================================

public void verifyTrue(

     boolean condition,

     String message) {

 if (condition) {

     System.out.println(
             "✅ Assertion Passed");

 }

 else {

     System.out.println(message);

     throw new AssertionError(message);
 }
}








 

 
//=========================================
 // CLOSE GAME
 // =========================================

 public void closeGameUsingYourWorkingLogic() {

     try {

         WebElement exitButton =
                 waitForClickable(
                  By.cssSelector(
                   "button[title='Exit game']"
                  )
                 );

         jsClick(exitButton);

         System.out.println(
                 "❌ Exit Game Clicked");

     } catch (Exception e) {

         System.out.println(
                 "⚠️ Exit Button Not Found");
     }
 }
 
 
 
    
    

    // =====================================
    // SAVE COOKIES
    // =====================================

    public void printCookies() {

        Set<Cookie> cookies =
                driver.manage().getCookies();

        System.out.println(
                "🍪 Total Cookies: "
                + cookies.size());

        for (Cookie cookie : cookies) {

            System.out.println(cookie);
        }
    }

    // =====================================
    // CLOSE BROWSER
    // =====================================

    public void closeBrowser() {

        driver.quit();

        System.out.println(
                "🛑 Browser Closed");
    }
}
