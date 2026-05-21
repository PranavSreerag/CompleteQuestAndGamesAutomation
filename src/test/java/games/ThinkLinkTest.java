package games;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseTest;

public class ThinkLinkTest extends BaseTest {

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
                "✅ THINKLINK TEST STARTED");
    }

    // =========================================
    // MAIN TEST
    // =========================================

    @Test
    public void playThinkLinkGame() {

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

            for (int i = 0; i < 4; i++) {

                scrollDown();

                sleep(1000);
            }

            // =====================================
            // OPEN THINKLINK
            // =====================================

            WebElement game =

                    waitForClickable(
                     By.xpath(
                      "//div[contains(text(),'ThinkLink')]"
                     )
                    );

            scrollIntoView(game);

            sleep(1000);

            jsClick(game);

            System.out.println(
                    "🧠 THINKLINK OPENED");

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

            jsClick(startButton);

            System.out.println(
                    "▶️ GAME STARTED");

            sleep(5000);

            // =====================================
            // START AUTOMATION
            // =====================================

            playAutomatically();

            System.out.println(
                    "✅ THINKLINK AUTOMATION FINISHED");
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
    // MAIN GAME LOGIC
    // =========================================

    public void playAutomatically() {

        for (int round = 1; round <= 20; round++) {

            try {

                System.out.println(
                        "\n🧠 ROUND : "
                        + round
                );

                sleep(3000);

                // =================================
                // GET ALL GRID CELLS
                // =================================

                List<WebElement> cells =

                        driver.findElements(
                         By.cssSelector(
                          ".memory-cell"
                         )
                        );

                // =================================
                // STORE PATTERN
                // =================================

                List<Integer> pattern =
                        new ArrayList<>();

                for (int i = 0; i < cells.size(); i++) {

                    try {

                        String className =

                                cells.get(i)
                                     .getAttribute(
                                      "class"
                                     );

                        // =========================
                        // DETECT HIGHLIGHTED CELLS
                        // =========================

                        if (
                            className.contains(
                             "pathHidden"
                            )
                        ) {

                            pattern.add(i);

                            System.out.println(
                                    "✅ Pattern Cell : "
                                    + i
                            );
                        }
                    }

                    catch (Exception e) {

                    }
                }

                // =================================
                // WAIT FOR PLAYER TURN
                // =================================

                sleep(3000);

                // =================================
                // RE-GET CELLS
                // =================================

                cells =

                        driver.findElements(
                         By.cssSelector(
                          ".memory-cell"
                         )
                        );

                // =================================
                // CLICK PATTERN
                // =================================

                for (Integer index : pattern) {

                    try {

                        WebElement cell =
                                cells.get(index);

                        //scrollIntoView(cell);

                        sleep(500);

                        actions.moveToElement(cell)
                               .pause(Duration.ofMillis(300))
                               .click()
                               .perform();

                        System.out.println(
                                "🟢 Clicked Cell : "
                                + index
                        );

                        sleep(800);
                    }

                    catch (Exception e) {

                        System.out.println(
                                "⚠️ Failed Clicking Cell : "
                                + index
                        );
                    }
                }

                // =================================
                // WAIT NEXT ROUND
                // =================================

                sleep(5000);

                // =================================
                // CHECK GAME OVER
                // =================================

                List<WebElement> gameOver =

                        driver.findElements(
                         By.xpath(
                          "//*[contains(text(),'Game Over')"
                        + " or contains(text(),'Failed')"
                        + " or contains(text(),'Score')]"
                         )
                        );

                if (gameOver.size() > 0) {

                    System.out.println(
                            "🏁 GAME OVER");

                    break;
                }
            }

            catch (Exception e) {

                System.out.println(
                        "⚠️ ROUND FAILED");

                e.printStackTrace();

                sleep(3000);
            }
        }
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
