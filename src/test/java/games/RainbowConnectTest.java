package games;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseTest;

public class RainbowConnectTest
        extends BaseTest {

    // =========================================
    // VARIABLES
    // =========================================

    int playerScore;
    int winScoreNums;

    // =========================================
    // BEFORE TEST
    // =========================================

    @BeforeTest
    public void beforeTest() {

        setup();

        openWebsite(
         "https://quega-staging.ashontech.in/home"
        );

        sleep(5000);

        System.out.println(
                "✅ RAINBOW CONNECT TEST STARTED");
    }

    // =========================================
    // TEST
    // =========================================

    @Test(priority = 1)
    public void playCirclonGame() {

        try {

            System.out.println(
                    "\n================================");

            System.out.println(
                    "🎮 STARTING RAINBOW CONNECT GAME");

            System.out.println(
                    "================================");

            // =================================
            // OPEN GAMES PAGE
            // =================================

            WebElement gamesButton =

                    waitForClickable(
                     By.xpath(
                      "//button[@aria-label='Games']"
                     )
                    );

            jsClick(gamesButton);

            sleep(4000);

            // =================================
            // SELECT CIRCLON
            // =================================

            WebElement circlonGame =

                    waitForClickable(
                     By.xpath(
                      "//div[contains(text(),'Rainbow Connect')]"
                     )
                    );

            scrollIntoView(circlonGame);

            sleep(1000);

            jsClick(circlonGame);

            System.out.println(
                    "✅ Rainbow Connect Selected");

            sleep(5000);
            
            
            
            
            // =================================
            // SCROLL TO LEADERBOARD
            // =================================

            scrollDown();

            sleep(2000);

            //scrollDown();

            sleep(3000);

            // =================================
            // GET USER SCORE
            // =================================

            WebElement scoreElement =

                    waitForPresence(
                     By.cssSelector(
                      "div[class='leaderboard-list'] div:nth-child(2) div:nth-child(4)"
                     )
                    );

            String scoreText1 =
                    scoreElement.getText();

            playerScore =
            		parseGameScore(scoreText1);
            
            
            
            
            
            System.out.println(
                    "🏆 PLAYER SCORE: "
                    + playerScore);
            
            
            
            
            
            
            

            // =================================
            // CLICK START
            // =================================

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
                    "▶️ Game Started");

            // =================================
            // START TIMER
            // =================================

            startGameTimer();

            // =================================
            // USER PLAYS MANUALLY
            // =================================

            System.out.println(
                    "🎮 USER CAN PLAY MANUALLY");

            System.out.println(
                    "⏳ Waiting For Game Over Screen...");

            // =================================
            // WAIT UNTIL GAME OVER SCREEN
            // =================================

            wait.until(driver -> {

                try {

                    return driver.findElement(
                            By.xpath(
                             "//*[contains(text(),'Game Over') "
                             + "or contains(text(),'Done') "
                             + "or contains(text(),'Play Again')]"
                            )
                    ).isDisplayed();

                }

                catch (Exception e) {

                    return false;
                }
            });

            System.out.println(
                    "🏁 Game Over Screen Detected");

            // =================================
            // STOP TIMER
            // =================================

            stopGameTimer();

            printGameDuration(
                    "Rainbow Connect"
            );

            sleep(3000);

            // =================================
            // CLICK DONE BUTTON
            // =================================

            try {
            	
            	WebElement xpscore=driver.findElement(By.xpath("//div[@class='win-stat-value']"));
            	
            	winScoreNums =
                        parseScore(
                        		xpscore.getText()
                        );

                System.out.println(
                        "🏆 XP WON: "
                        + winScoreNums);
            	
                WebElement doneButton =

                        waitForClickable(
                         By.xpath(
                          "//button[contains(@class,'done') "
                          + "or contains(text(),'Done')]"
                         )
                        );

                jsClick(doneButton);

                System.out.println(
                        "✅ Done Button Clicked");
            }

            catch (Exception e) {

                System.out.println(
                        "⚠️ Done Button Not Found");
            }

            sleep(5000);

            // =================================
            // GO BACK TO GAME PAGE
            // =================================
/*
            try {

                WebElement backButton =

                        waitForClickable(
                         By.cssSelector(
                          "button.game-page-back-btn"
                         )
                        );

                jsClick(backButton);

                System.out.println(
                        "⬅️ Back Button Clicked");
            }

            catch (Exception e) {

                System.out.println(
                        "⚠️ Back Button Not Found");
            }

            sleep(5000);
*/
            // =================================
            // SCROLL TO LEADERBOARD
            // =================================

            scrollDown();

            sleep(2000);

            //scrollDown();

            sleep(6000);

            // =================================
            // GET USER SCORE
            // =================================

            WebElement scoreElement1 =

                    waitForPresence(
                     By.cssSelector(
                      "div[class='leaderboard-list'] div:nth-child(2) div:nth-child(4)"
                     )
                    );

            String scoreText2 =
                    scoreElement1.getText();

            playerScore =
            		parseGameScore(scoreText2);
            
            
            
            
            
            Assert.assertEquals(
                    scoreText1,
                    scoreText2+winScoreNums,

                    "❌ XP Validation Succeded"
            );
            

            // =================================
            // PRINT SCORE
            // =================================

            System.out.println(
                    "\n================================");

            System.out.println(
                    "🏆 PLAYER SCORE: "
                    + playerScore);

            System.out.println(
                    "================================");

            System.out.println(
                    "✅ RAINBOW CONNECT TEST COMPLETED");
        }

        catch (Exception e) {

            System.out.println(
                    "❌ ERROR: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }

    // =========================================
    // AFTER TEST
    // =========================================

    @AfterTest
    public void afterTest() {

        tearDown();
    }
}
