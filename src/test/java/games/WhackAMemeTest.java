package games;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseTest;

public class WhackAMemeTest extends BaseTest {

    Actions actions;

    // =========================================
    // BEFORE TEST
    // =========================================

    @BeforeTest
    public void beforeTest() {

        setup();

        actions = new Actions(driver);

        openWebsite(
         "https://quega-staging.ashontech.in/home"
        );

        sleep(5000);

        System.out.println(
                "✅ WHACK-A-MEME TEST STARTED");
    }

    // =========================================
    // MAIN TEST
    // =========================================

    @Test
    public void playWhackAMemeGame() {

        try {

            // =====================================
            // OPEN GAMES PAGE
            // =====================================

            click(
             By.xpath(
              "//button[@aria-label='Games']"
             )
            );

            sleep(3000);

            // =====================================
            // SCROLL DOWN
            // =====================================

            for (int i = 0; i < 5; i++) {

                scrollDown();

                sleep(1000);
            }

            // =====================================
            // OPEN GAME
            // =====================================

            WebElement game =

                    waitForClickable(
                     By.xpath(
                      "//div[contains(text(),'Whack a Meme')]"
                     )
                    );

            scrollIntoView(game);

            sleep(1000);

            jsClick(game);

            System.out.println(
                    "😂 WHACK-A-MEME OPENED");

            sleep(4000);

            // =====================================
            // START GAME
            // =====================================

            WebElement startButton =

                    waitForClickable(
                     By.xpath(
                      "//button[contains(text(),'Start')]"
                     )
                    );

            scrollIntoView(startButton);

            sleep(1000);

            jsClick(startButton);

            System.out.println(
                    "▶️ GAME STARTED");

            sleep(3000);

            // =====================================
            // START AUTOMATION
            // =====================================

            playAutomatically();

            System.out.println(
                    "✅ WHACK-A-MEME AUTOMATION FINISHED");
        }

        catch (Exception e) {

            System.out.println(
                    "❌ ERROR : "
                    + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =========================================
    // GAME AUTOMATION
    // =========================================

    public void playAutomatically() {

        long startTime =
                System.currentTimeMillis();

        // =====================================
        // PLAY FOR 30 SECONDS
        // =====================================

        while (
            System.currentTimeMillis()
            - startTime
            < 30000
        ) {

            try {

                // =================================
                // GET ALL HOLES
                // =================================

                List<WebElement> holes =

                        driver.findElements(
                         By.cssSelector(
                          ".hole"
                         )
                        );

                // =================================
                // FIND ACTIVE MEME
                // =================================

                for (WebElement hole : holes) {

                    try {

                        String className =
                                hole.getAttribute(
                                 "class"
                                );

                        String html =
                                hole.getAttribute(
                                 "innerHTML"
                                );

                        // =========================
                        // DETECT MEME APPEARANCE
                        // =========================

                        boolean memeVisible =

                                className.contains(
                                 "active"
                                )

                                ||

                                className.contains(
                                 "up"
                                )

                                ||

                                className.contains(
                                 "show"
                                )

                                ||

                                html.contains(
                                 "<img"
                                );

                        // =========================
                        // CLICK MEME
                        // =========================

                        if (memeVisible) {

                           // scrollIntoView(hole);

                            actions.moveToElement(hole)
                                   .pause(Duration.ofMillis(50))
                                   .click()
                                   .perform();

                            System.out.println(
                                    "🔨 MEME WHACKED");

                            sleep(120);
                        }
                    }

                    catch (Exception e) {

                    }
                }

                sleep(100);
            }

            catch (Exception e) {

                System.out.println(
                        "⚠️ CLICK FAILED");
            }
        }

        System.out.println(
                "🏁 30 SECONDS COMPLETED");
    }

    // =========================================
    // AFTER TEST
    // =========================================

    @AfterTest
    public void afterTest() {

        try {

            sleep(5000);

            closeBrowser();
        }

        catch (Exception e) {

            closeBrowser();
        }
    }
}