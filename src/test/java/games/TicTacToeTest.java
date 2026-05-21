package games;

import base.BaseTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.testng.annotations.Test;

import java.util.List;

public class TicTacToeTest extends BaseTest {

    // =========================================
    // TIC TAC TOE AUTOMATION
    // =========================================

    @Test
    public void playTicTacToe() {

        try {

            // =====================================
            // SETUP
            // =====================================

            setup();

            openWebsite(
             "https://quega-staging.ashontech.in/home"
            );

            sleep(5000);

            System.out.println(
                    "✅ TIC TAC TOE TEST STARTED"
            );

            // =====================================
            // OPEN GAMES PAGE
            // =====================================

            WebElement gamesButton = waitForClickable(

                    By.xpath(
                     "//button[@aria-label='Games']"
                    )
            );

            jsClick(gamesButton);

            sleep(4000);

            // =====================================
            // SCROLL DOWN
            // =====================================

            scrollDown();

            sleep(2000);

            scrollDown();

            sleep(2000);

            // =====================================
            // OPEN TIC TAC TOE
            // =====================================

            WebElement ticTacToeGame = waitForVisibility(

                    By.xpath(
                     "//div[contains(text(),'Tic Tac Toe')]"
                    )
            );

            scrollIntoView(ticTacToeGame);

            sleep(2000);

            jsClick(ticTacToeGame);

            System.out.println(
                    "✅ Tic Tac Toe Opened"
            );

            sleep(5000);

            // =====================================
            // CLICK START
            // =====================================

            WebElement startButton = waitForClickable(

                    By.xpath(
                     "//button[contains(text(),'Start')]"
                    )
            );

            jsClick(startButton);

            System.out.println(
                    "▶️ Game Started"
            );

            sleep(5000);

            // =====================================
            // PLAY GAME
            // =====================================

            playGameAutomatically();

            sleep(5000);

            // =====================================
            // CLOSE GAME
            // =====================================

            closeGameUsingYourWorkingLogic();

            sleep(3000);

            try {

                WebElement yesButton = waitForClickable(

                        By.xpath(
                         "//button[normalize-space()='Yes']"
                        )
                );

                jsClick(yesButton);

                System.out.println(
                        "✅ Game Closed Successfully"
                );
            }

            catch (Exception e) {

                System.out.println(
                        "⚠️ Yes Button Not Found"
                );
            }

            sleep(3000);
        }

        catch (Exception e) {

            System.out.println(
                    "❌ ERROR : "
                    + e.getMessage()
            );

            e.printStackTrace();
        }

        finally {

            closeBrowser();
        }
    }

    // =========================================
    // PLAY TIC TAC TOE
    // =========================================

    public void playGameAutomatically() {

        try {

            // =====================================
            // GET ALL CELLS
            // =====================================

            List<WebElement> cells = driver.findElements(

                    By.cssSelector(".board .cell")
            );

            System.out.println(
                    "✅ Total Cells Found : "
                    + cells.size()
            );

            // =====================================
            // SIMPLE WINNING STRATEGY
            // =====================================

            int[] moves = {

                    0, // top left
                    4, // center
                    8, // bottom right
                    2, // top right
                    6  // bottom left
            };

            for (int move : moves) {

                try {

                    WebElement cell =
                            cells.get(move);

                    // =========================
                    // CHECK IF CELL EMPTY
                    // =========================

                    String cellText =
                            cell.getText().trim();

                    if (cellText.isEmpty()) {

                        scrollIntoView(cell);

                        sleep(500);

                        jsClick(cell);

                        System.out.println(

                                "✅ Clicked Cell : "
                                + move
                        );

                        sleep(2000);

                        // =====================
                        // CHECK GAME OVER
                        // =====================

                        if (isGameFinished()) {

                            System.out.println(
                                    "🏆 GAME FINISHED"
                            );

                            break;
                        }
                    }
                }

                catch (Exception e) {

                    System.out.println(

                            "❌ Could Not Click Move : "
                            + move
                    );
                }
            }

            System.out.println(
                    "✅ Tic Tac Toe Automation Completed"
            );
        }

        catch (Exception e) {

            System.out.println(
                    "❌ Gameplay Error : "
                    + e.getMessage()
            );
        }
    }

    // =========================================
    // CHECK GAME FINISHED
    // =========================================

    public boolean isGameFinished() {

        try {

            List<WebElement> gameOverText = driver.findElements(

                    By.xpath(
                     "//*[contains(text(),'Won') or contains(text(),'Draw') or contains(text(),'Game Over')]"
                    )
            );

            return !gameOverText.isEmpty();
        }

        catch (Exception e) {

            return false;
        }
    }
}
