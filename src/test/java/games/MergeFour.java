package games;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;

public class MergeFour extends BaseTest {

    Random random = new Random();

    // =====================================
    // SETUP
    // =====================================

    @BeforeClass
    public void initialize() {

        setup();

        openWebsite(
         "https://quega-staging.ashontech.in/game?name=Merge%20Four&type=&id=aebfd7cf-3ca1-49e5-bb0a-b541c11862a5"
        );

        sleep(5000);

        System.out.println(
                "✅ Merge Four Opened");
    }

    // =====================================
    // PLAY MERGE FOUR
    // =====================================

    @Test(priority = 1)
    public void playMergeFour() {

        try {

            System.out.println(
                    "\n================================");

            System.out.println(
                    "🎮 STARTING MERGE FOUR");

            System.out.println(
                    "================================");

            // =================================
            // CLICK START BUTTON
            // =================================

            WebElement startButton =

                    waitForPresence(
                     By.xpath(
                      "//button[contains(text(),'Start')]"
                     )
                    );

            jsClick(startButton);

            System.out.println(
                    "▶️ Start Clicked");

            sleep(5000);

            // =================================
            // GAME LOOP
            // =================================

            for (int i = 0; i < 50; i++) {

                System.out.println(
                        "\n========== MOVE "
                        + (i + 1)
                        + " ==========");

                // =================================
                // FIND TOP ROW CELLS
                // =================================

                List<WebElement> cells =

                        driver.findElements(
                         By.cssSelector(
                          ".flexconnect .cell1"
                         )
                        );

                System.out.println(
                        "✅ Total Columns Found: "
                        + cells.size());

                // =================================
                // IF NO CELLS FOUND
                // =================================

                if (cells.isEmpty()) {

                    System.out.println(
                            "❌ No Cells Found");

                    break;
                }

                // =================================
                // RANDOM COLUMN
                // =================================

                int randomMove =
                        random.nextInt(
                         cells.size()
                        );

                WebElement selectedCell =
                        cells.get(randomMove);

                // =================================
                // SCROLL INTO VIEW
                // =================================

                //scrollIntoView(selectedCell);

                sleep(1000);

                // =================================
                // CLICK CELL
                // =================================

                jsClick(selectedCell);

                System.out.println(
                        "🎯 Clicked Column: "
                        + (randomMove + 1));

                // =================================
                // WAIT 10 SECONDS
                // =================================

                sleep(100);

                // =================================
                // GAME OVER CHECK
                // =================================

                if (driver.getPageSource()
                        .contains("Game Over")) {

                    System.out.println(
                            "❌ GAME OVER");

                    break;
                }

                // =================================
                // WIN CHECK
                // =================================

                if (driver.getPageSource()
                        .contains("Winner")) {

                    System.out.println(
                            "🏆 WINNER FOUND");

                    break;
                }
            }

            System.out.println(
                    "✅ MERGE FOUR COMPLETED");
        }

        catch (Exception e) {

            System.out.println(
                    "❌ ERROR: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }
}