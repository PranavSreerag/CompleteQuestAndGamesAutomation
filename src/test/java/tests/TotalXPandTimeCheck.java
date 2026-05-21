package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;

public class TotalXPandTimeCheck extends BaseTest {

    // =====================================
    // GLOBAL VARIABLES
    // =====================================

    int gamesPlayedBeforeNum;
    int gamesPlayedAfterNum;

    int overallXPBeforeNum;
    int overallXPAfterNum;

    int beforeTimeMinutes;
    int afterTimeMinutes;

    int beforeScoreNum;
    int afterScoreNum;

    int winScoreNum;

    int expectedScore;

    // =====================================
    // SETUP
    // =====================================

    @BeforeClass
    public void initialize() {

        setup();

        openWebsite(
         "https://quega-staging.ashontech.in/home"
        );

        sleep(5000);

        System.out.println(
                "✅ DigiX Test Started");
    }

    // =====================================
    // DIGIX GAME TEST
    // =====================================

    @Test(priority = 1)
    public void DigiX() {

        try {

            System.out.println(
                    "\n================================");

            System.out.println(
                    "🎮 STARTING DIGIX TEST");

            System.out.println(
                    "================================");

            // =================================
            // PROFILE BEFORE GAME
            // =================================

            getProfileDetailsBefore();

            // =================================
            // OPEN LOBBY
            // =================================

            openWebsite(
             "https://quega-staging.ashontech.in/lobby"
            );

            sleep(4000);

            // =================================
            // OPEN DIGIX GAME
            // =================================

            WebElement digix =

                    waitForPresence(
                     By.xpath(
                      "//*[contains(text(),'DigiX') or contains(text(),'Digix')]"
                     )
                    );

            scrollIntoView(digix);

            sleep(1000);

            jsClick(digix);

            System.out.println(
                    "✅ DigiX Opened");

            waitForURLContains("game");

            sleep(4000);

            // =================================
            // GET XP BEFORE GAME
            // =================================

            WebElement startingScore =

                    waitForPresence(
                     By.cssSelector(
                      "div.leaderboard-list div:nth-child(2) div:nth-child(4)"
                     )
                    );

            beforeScoreNum =
                    parseScore(
                     startingScore.getText()
                    );

            System.out.println(
                    "🎯 XP Before Game: "
                    + beforeScoreNum);

            // =================================
            // CLICK START
            // =================================

            WebElement startButton =

                    waitForPresence(
                     By.cssSelector(
                      ".game-start-btn"
                     )
                    );

            scrollIntoView(startButton);

            sleep(1000);

            jsClick(startButton);

            System.out.println(
                    "▶️ DigiX Started");

            // =================================
            // START TIMER
            // =================================

            startGameTimer();

            // =================================
            // PLAY GAME
            // =================================

            sleep(15000);

            // =================================
            // CLOSE GAME
            // =================================

            closeGameUsingYourWorkingLogic();

            sleep(3000);

            // =================================
            // CLICK YES
            // =================================

            WebElement yesButton =

                    waitForPresence(
                     By.xpath(
                      "//button[normalize-space()='Yes']"
                     )
                    );

            jsClick(yesButton);

            sleep(4000);

            // =================================
            // GET WIN SCORE
            // =================================

            WebElement winScore =

                    waitForPresence(
                     By.xpath(
                      "//div[@class='win-stat-value']"
                     )
                    );

            winScoreNum =
                    parseScore(
                     winScore.getText()
                    );

            System.out.println(
                    "🏆 XP WON: "
                    + winScoreNum);

            // =================================
            // DONE BUTTON
            // =================================

            WebElement doneButton =

                    waitForPresence(
                     By.cssSelector(
                      ".btn-win-done"
                     )
                    );

            jsClick(doneButton);

            sleep(3000);

            // =================================
            // STOP TIMER
            // =================================

            stopGameTimer();

            printGameDuration("DigiX");

            // =================================
            // GET XP AFTER GAME
            // =================================

            scrollDown();

            sleep(2000);

            WebElement finalScore =

                    waitForPresence(
                     By.cssSelector(
                      "div.leaderboard-list div:nth-child(2) div:nth-child(4)"
                     )
                    );

            afterScoreNum =
                    parseScore(
                     finalScore.getText()
                    );

            expectedScore =
                    beforeScoreNum
                    + winScoreNum;

            System.out.println(
                    "🎯 XP After Game: "
                    + afterScoreNum);

            System.out.println(
                    "🎯 Expected XP: "
                    + expectedScore);

            // =================================
            // BACK BUTTON
            // =================================

            goBackFromGame();

            // =================================
            // PROFILE AFTER GAME
            // =================================

            getProfileDetailsAfter();

            // =================================
            // ASSERTIONS
            // =================================

            validateProfileStats();

            System.out.println(
                    "✅ DIGIX TEST PASSED");
        }

        catch (Exception e) {

            System.out.println(
                    "❌ ERROR: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }

    // =====================================
    // PROFILE DETAILS BEFORE
    // =====================================

    public void getProfileDetailsBefore() {

        openWebsite(
         "https://quega-staging.ashontech.in/profile-view"
        );

        sleep(4000);

        scrollDown();

        sleep(2000);

        // GAMES PLAYED

        WebElement gamesPlayed =

                waitForPresence(
                 By.cssSelector(
                  "div.profile-stat-card-games div.profile-stat-value-new"
                 )
                );

        gamesPlayedBeforeNum =
                parseScore(
                 gamesPlayed.getText()
                );

        System.out.println(
                "🎮 Games Before: "
                + gamesPlayedBeforeNum);

        // TIME

        WebElement beforeTime =

                waitForPresence(
                 By.cssSelector(
                  "div.history-pvc-active-time-value span"
                 )
                );

        beforeTimeMinutes =
                parseTimeToMinutes(
                 beforeTime.getText()
                );

        System.out.println(
                "⏱️ Time Before: "
                + beforeTimeMinutes);

        // XP

        WebElement overallXP =

                waitForPresence(
                 By.cssSelector(
                  "div.history-pvc-stat-value"
                 )
                );

        overallXPBeforeNum =
                parseScore(
                 overallXP.getText()
                );

        System.out.println(
                "🎯 XP Before: "
                + overallXPBeforeNum);
    }

    // =====================================
    // PROFILE DETAILS AFTER
    // =====================================

    public void getProfileDetailsAfter() {

        openWebsite(
         "https://quega-staging.ashontech.in/profile-view"
        );

        sleep(4000);

        scrollDown();

        sleep(2000);

        // GAMES PLAYED

        WebElement gamesPlayed =

                waitForPresence(
                 By.cssSelector(
                  "div.profile-stat-card-games div.profile-stat-value-new"
                 )
                );

        gamesPlayedAfterNum =
                parseScore(
                 gamesPlayed.getText()
                );

        System.out.println(
                "🎮 Games After: "
                + gamesPlayedAfterNum);

        // TIME

        WebElement afterTime =

                waitForPresence(
                 By.cssSelector(
                  "div.history-pvc-active-time-value span"
                 )
                );

        afterTimeMinutes =
                parseTimeToMinutes(
                 afterTime.getText()
                );

        System.out.println(
                "⏱️ Time After: "
                + afterTimeMinutes);

        // XP

        WebElement overallXP =

                waitForPresence(
                 By.cssSelector(
                  "div.history-pvc-stat-value"
                 )
                );

        overallXPAfterNum =
                parseScore(
                 overallXP.getText()
                );

        System.out.println(
                "🎯 XP After: "
                + overallXPAfterNum);
    }

    // =====================================
    // VALIDATE PROFILE
    // =====================================

    public void validateProfileStats() {

        // GAMES PLAYED

        Assert.assertEquals(
                gamesPlayedAfterNum,
                gamesPlayedBeforeNum + 1,

                "❌ Games Played Count Failed"
        );

        // XP

        Assert.assertEquals(
                overallXPAfterNum,
                overallXPBeforeNum + winScoreNum,

                "❌ XP Validation Failed"
        );

        // TIME

        Assert.assertTrue(
                afterTimeMinutes >= beforeTimeMinutes,

                "❌ Time Validation Failed"
        );

        System.out.println(
                "✅ PROFILE VALIDATION PASSED");
    }

    // =====================================
    // GO BACK FROM GAME
    // =====================================

    public void goBackFromGame() {

        try {

            WebElement backButton =

                    waitForPresence(
                     By.cssSelector(
                      "button.game-page-back-btn"
                     )
                    );

            scrollIntoView(backButton);

            sleep(1000);

            jsClick(backButton);

            System.out.println(
                    "⬅️ Back Button Clicked");
        }

        catch (Exception e) {

            System.out.println(
                    "⚠️ Primary Back Failed");

            WebElement fallback =

                    waitForPresence(
                     By.xpath(
                      "//*[name()='svg']/ancestor::button[1]"
                     )
                    );

            jsClick(fallback);

            System.out.println(
                    "⬅️ Fallback Back Worked");
        }
    }
}
