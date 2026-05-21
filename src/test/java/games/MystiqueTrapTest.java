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

public class MystiqueTrapTest extends BaseTest {

    Actions actions;

    // =========================================
    // BOARD
    // =========================================

    final int SIZE = 12;

    String[][] board =
            new String[SIZE][SIZE];

    boolean[][] visited =
            new boolean[SIZE][SIZE];

    // =========================================
    // BEFORE TEST
    // =========================================

    @BeforeTest
    public void beforeTest() {

        setup();

        actions =
                new Actions(driver);

        openWebsite(
         "https://quega-staging.ashontech.in/home"
        );

        sleep(5000);

        System.out.println(
                "✅ MYSTIQUE TRAP TEST STARTED");
    }

    // =========================================
    // MAIN TEST
    // =========================================

    @Test
    public void playMystiqueTrap() {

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

            for (int i = 0; i < 6; i++) {

                scrollDown();

                sleep(1000);
            }

            // =====================================
            // OPEN GAME
            // =====================================

            WebElement game =

                    waitForClickable(
                     By.xpath(
                      "//div[contains(text(),'Mystique Trap')]"
                     )
                    );

            scrollIntoView(game);

            sleep(1000);

            jsClick(game);

            System.out.println(
                    "💣 MYSTIQUE TRAP OPENED");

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

            sleep(5000);

            // =====================================
            // READ BOARD
            // =====================================

            readBoard();

            // =====================================
            // PLAY GAME
            // =====================================

            playGame();

            System.out.println(
                    "✅ AUTOMATION FINISHED");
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
    // READ BOARD
    // =========================================

    public void readBoard() {

        System.out.println(
                "\n📋 READING BOARD\n");

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {

                try {

                    WebElement cell =

                            driver.findElement(
                             By.id(
                              "row"
                              + row
                              + "column"
                              + col
                             )
                            );

                    String className =
                            cell.getAttribute(
                             "class"
                            );

                    String text =
                            cell.getText()
                                .trim();

                    // =============================
                    // DETECT BOMB
                    // =============================

                    if (
                        className.contains("pig")
                    ) {

                        board[row][col] =
                                "B";

                        System.out.print(
                                "B "
                        );
                    }

                    // =============================
                    // DETECT EMPTY
                    // =============================

                    else if (
                        className.contains("zero")
                    ) {

                        board[row][col] =
                                "0";

                        System.out.print(
                                "0 "
                        );
                    }

                    // =============================
                    // DETECT NUMBER
                    // =============================

                    else if (
                        text.matches("\\d+")
                    ) {

                        board[row][col] =
                                text;

                        System.out.print(
                                text + " "
                        );
                    }

                    else {

                        board[row][col] =
                                "?";

                        System.out.print(
                                "? "
                        );
                    }
                }

                catch (Exception e) {

                    board[row][col] =
                            "?";

                    System.out.print(
                            "? "
                    );
                }
            }

            System.out.println();
        }

        System.out.println(
                "\n✅ BOARD READ SUCCESSFULLY");
    }

    // =========================================
    // PLAY GAME
    // =========================================

    public void playGame() {

        System.out.println(
                "\n🤖 STARTING AUTOMATION\n");

        int safeClicks = 0;

        // =====================================
        // CLICK SAFE CELLS
        // =====================================

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {

                try {

                    // =============================
                    // SKIP BOMBS
                    // =============================

                    if (
                        board[row][col]
                        .equals("B")
                    ) {

                        continue;
                    }

                    WebElement cell =

                            driver.findElement(
                             By.id(
                              "row"
                              + row
                              + "column"
                              + col
                             )
                            );

                    scrollIntoView(cell);

                    // =============================
                    // CLICK SAFE CELL
                    // =============================

                    actions.moveToElement(cell)
                           .pause(Duration.ofMillis(80))
                           .click()
                           .perform();

                    visited[row][col] =
                            true;

                    safeClicks++;

                    System.out.println(
                            "✅ CLICKED SAFE CELL : "
                            + row
                            + ","
                            + col
                    );

                    sleep(120);

                    // =============================
                    // CHECK GAME OVER
                    // =============================

                    List<WebElement> winText =

                            driver.findElements(
                             By.xpath(
                              "//*[contains(text(),'Winner')"
                            + " or contains(text(),'Victory')"
                            + " or contains(text(),'Completed')"
                            + " or contains(text(),'You Win')]"
                             )
                            );

                    if (winText.size() > 0) {

                        System.out.println(
                                "\n🏆 GAME WON");

                        return;
                    }
                }

                catch (Exception e) {

                    System.out.println(
                            "⚠️ FAILED : "
                            + row
                            + ","
                            + col
                    );
                }
            }
        }

        System.out.println(
                "\n🎯 SAFE CLICKS : "
                + safeClicks);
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