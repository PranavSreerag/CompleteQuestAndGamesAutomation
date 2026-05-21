package games;

import base.BaseTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.testng.annotations.Test;

public class SnakeAndLadderTest extends BaseTest {

    // =========================================
    // SNAKE AND LADDER AUTOMATION
    // =========================================

    @Test
    public void playSnakeAndLadder() {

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
                    "✅ SNAKE & LADDER TEST STARTED"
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
            // OPEN SNAKE & LADDER
            // =====================================

            WebElement snakeGame = waitForVisibility(

                    By.xpath(
                     "//div[contains(text(),'Snakes & Ladders')]"
                    )
            );

            scrollIntoView(snakeGame);

            sleep(2000);

            jsClick(snakeGame);

            System.out.println(
                    "✅ Snake & Ladder Opened"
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

            scrollIntoView(startButton);

            sleep(1000);

            jsClick(startButton);

            System.out.println(
                    "▶️ Game Started"
            );

            sleep(5000);

            // =====================================
            // START GAME TIMER
            // =====================================

            startGameTimer();

            // =====================================
            // PLAY GAME
            // =====================================

            playSnakeLadderGame();

            // =====================================
            // STOP TIMER
            // =====================================

            stopGameTimer();

            printGameDuration(
                    "Snake & Ladder"
            );

            sleep(3000);

            // =====================================
            // CLOSE GAME
            // =====================================

            closeGameUsingYourWorkingLogic();

            sleep(3000);

            // =====================================
            // CLICK YES BUTTON
            // =====================================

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

            System.out.println(
                    "✅ SNAKE & LADDER TEST COMPLETED"
            );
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
    // PLAY GAME AUTOMATICALLY
    // =========================================

    public void playSnakeLadderGame() {

        try {

            System.out.println(
                    "🎲 Starting Dice Automation..."
            );

            // =====================================
            // LOOP FOR DICE ROLLS
            // =====================================

            for (int i = 1; i <= 100; i++) {

                try {

                    // =============================
                    // CHECK GAME OVER
                    // =============================

                    if (isGameFinished()) {

                        System.out.println(
                                "🏆 GAME FINISHED"
                        );

                        break;
                    }

                    // =============================
                    // FIND DICE BUTTON
                    // =============================

                    WebElement diceButton = waitForClickable(

                            By.cssSelector(
                             "button.snake-ladder-dice"
                            )
                    );

                    scrollIntoView(diceButton);

                    sleep(500);

                    jsClick(diceButton);

                    System.out.println(

                            "🎲 Dice Rolled : "
                            + i
                    );

                    // =============================
                    // WAIT FOR PLAYER MOVEMENT
                    // =============================

                    sleep(4000);
                }

                catch (Exception e) {

                    System.out.println(

                            "⚠️ Could Not Roll Dice : "
                            + i
                    );
                }
            }

            System.out.println(
                    "✅ Snake & Ladder Automation Completed"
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

            return !driver.findElements(

                    By.xpath(
                     "//*[contains(text(),'Won') or contains(text(),'Winner') or contains(text(),'Game Over')]"
                    )

            ).isEmpty();
        }

        catch (Exception e) {

            return false;
        }
    }
}