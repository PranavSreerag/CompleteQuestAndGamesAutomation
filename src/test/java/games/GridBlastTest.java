package games;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseTest;

public class GridBlastTest extends BaseTest {

    Actions actions;

    Random random = new Random();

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
                "✅ GRID BLAST TEST STARTED");
    }

    // =========================================
    // MAIN TEST
    // =========================================

    @Test
    public void playGridBlastGame() {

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
            // OPEN GRID BLAST
            // =====================================

            WebElement game =

                    waitForClickable(
                     By.xpath(
                      "//div[contains(text(),'Grid Blast')]"
                     )
                    );

            scrollIntoView(game);

            sleep(1000);

            jsClick(game);

            System.out.println(
                    "💣 GRID BLAST OPENED");

            sleep(500);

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

            sleep(400);

            // =====================================
            // PLAY GAME
            // =====================================

            playGridBlastAutomatically();

            System.out.println(
                    "✅ GRID BLAST AUTOMATION FINISHED");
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
    // AUTOMATION LOGIC
    // =========================================

    public void playGridBlastAutomatically() {

        Set<Integer> clickedCells =
                new HashSet<>();

        int safeMoves = 0;

        while (safeMoves < 60) {

            try {

                // =================================
                // GET ALL CELLS
                // =================================

                List<WebElement> cells =

                        driver.findElements(
                         By.cssSelector(
                          "div[class*='_cell_']"
                         )
                        );

                if (cells.size() == 0) {

                    System.out.println(
                            "❌ NO CELLS FOUND");

                    break;
                }

                // =================================
                // SELECT RANDOM UNCLICKED CELL
                // =================================

                int index;

                do {

                    index =
                     random.nextInt(
                      cells.size()
                     );

                }

                while (
                    clickedCells.contains(index)
                );

                clickedCells.add(index);

                WebElement cell =
                        cells.get(index);

                scrollIntoView(cell);

                sleep(300);

                // =================================
                // CLICK CELL
                // =================================

                actions.moveToElement(cell)
                       .pause(Duration.ofMillis(200))
                       .click()
                       .perform();

                System.out.println(
                        "🟩 CLICKED CELL : "
                        + index
                );

                sleep(200);

                // =================================
                // CHECK FOR GAME OVER
                // =================================

                List<WebElement> gameOver =

                        driver.findElements(
                         By.xpath(
                          "//*[contains(text(),'Game Over')"
                        + " or contains(text(),'Lost')"
                        + " or contains(text(),'Boom')"
                        + " or contains(text(),'Try Again')]"
                         )
                        );

                if (gameOver.size() > 0) {

                    System.out.println(
                            "💥 BOMB HIT");

                    break;
                }

                // =================================
                // CHECK FOR WIN
                // =================================

                List<WebElement> winner =

                        driver.findElements(
                         By.xpath(
                          "//*[contains(text(),'Winner')"
                        + " or contains(text(),'Victory')"
                        + " or contains(text(),'You Won')]"
                         )
                        );

                if (winner.size() > 0) {

                    System.out.println(
                            "🏆 GAME WON");

                    break;
                }

                // =================================
                // PRINT BOARD STATUS
                // =================================

                printBoard();

                safeMoves++;

                sleep(1000);
            }

            catch (Exception e) {

                System.out.println(
                        "⚠️ MOVE FAILED");

                sleep(100);
            }
        }
    }

    // =========================================
    // PRINT BOARD
    // =========================================

    public void printBoard() {

        try {

            List<WebElement> rows =

                    driver.findElements(
                     By.cssSelector(
                      "div[class*='_row_']"
                     )
                    );

            System.out.println(
                    "\n================ BOARD ================");

            for (WebElement row : rows) {

                List<WebElement> cols =

                        row.findElements(
                         By.cssSelector(
                          "div[class*='_cell_']"
                         )
                        );

                for (WebElement col : cols) {

                    String text =
                            col.getText().trim();

                    if (text.isEmpty()) {

                        text = "■";
                    }

                    System.out.print(
                            text + " "
                    );
                }

                System.out.println();
            }

            System.out.println(
                    "=======================================\n");
        }

        catch (Exception e) {

            System.out.println(
                    "⚠️ BOARD PRINT FAILED");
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