package games;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseTest;

public class ChessTest extends BaseTest {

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
                "✅ CHESS TEST STARTED");
    }

    // =========================================
    // MAIN TEST
    // =========================================

    @Test
    public void playChessGame() {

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
            // OPEN CHESS GAME
            // =====================================

            WebElement chessGame =

                    waitForClickable(
                     By.xpath(
                      "//*[contains(text(),'Chess')]"
                     )
                    );

            scrollIntoView(chessGame);

            sleep(1000);

            jsClick(chessGame);

            System.out.println(
                    "♟️ Chess Opened");

            sleep(5000);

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
                    "▶️ Game Started");

            sleep(5000);

            // =====================================
            // START AUTOMATION
            // =====================================

            playChessAutomatically();

            System.out.println(
                    "✅ CHESS AUTOMATION FINISHED");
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
    // AUTOMATIC CHESS PLAYER
    // =========================================

    public void playChessAutomatically() {

        Random random = new Random();

        for (int move = 1; move <= 50; move++) {

            try {

                System.out.println(
                        "\n♟️ MOVE : " + move);

                // =================================
                // GET MOVABLE PIECES
                // =================================

                List<WebElement> movablePieces =

                        driver.findElements(
                         By.cssSelector(
                          ".movable-piece"
                         )
                        );

                if (movablePieces.size() == 0) {

                    System.out.println(
                            "❌ NO MOVABLE PIECES FOUND");

                    break;
                }

                // =================================
                // SELECT RANDOM PIECE
                // =================================

                WebElement selectedPiece =

                        movablePieces.get(
                         random.nextInt(
                          movablePieces.size()
                         )
                        );

                scrollIntoView(selectedPiece);

                sleep(1000);

                // =================================
                // CLICK PIECE
                // =================================

                actions.moveToElement(selectedPiece)
                       .pause(Duration.ofMillis(500))
                       .click()
                       .perform();

                System.out.println(
                        "✅ PIECE SELECTED");

                sleep(2000);

                // =================================
                // GET ALL BOARD CELLS
                // =================================

                List<WebElement> boardSquares =

                        driver.findElements(
                         By.cssSelector(
                          ".chess-square"
                         )
                        );

                // =================================
                // FIND POSSIBLE MOVES
                // =================================

                List<WebElement> possibleMoves =
                        new ArrayList<>();

                for (WebElement square : boardSquares) {

                    try {

                        String className =
                                square.getAttribute(
                                 "class"
                                );

                        // =========================
                        // CHECK HIGHLIGHTED CELLS
                        // =========================

                        if (
                            className.contains("highlight")
                            ||
                            className.contains("valid")
                            ||
                            className.contains("possible")
                            ||
                            className.contains("target")
                            ||
                            className.contains("selected")
                        ) {

                            possibleMoves.add(square);
                        }
                    }

                    catch (Exception e) {

                    }
                }

                // =================================
                // FALLBACK
                // =================================

                if (possibleMoves.size() == 0) {

                    for (WebElement square : boardSquares) {

                        try {

                            boolean hasPiece =

                                    square.findElements(
                                     By.cssSelector(
                                      ".chess-piece"
                                     )
                                    ).size() > 0;

                            if (!hasPiece) {

                                possibleMoves.add(square);
                            }
                        }

                        catch (Exception e) {

                        }
                    }
                }

                // =================================
                // NO POSSIBLE MOVES
                // =================================

                if (possibleMoves.size() == 0) {

                    System.out.println(
                            "❌ NO POSSIBLE MOVES");

                    continue;
                }

                // =================================
                // SELECT TARGET CELL
                // =================================

                WebElement targetSquare =

                        possibleMoves.get(
                         random.nextInt(
                          possibleMoves.size()
                         )
                        );

                scrollIntoView(targetSquare);

                sleep(1000);

                // =================================
                // MOVE PIECE
                // =================================

                actions.moveToElement(targetSquare)
                       .pause(Duration.ofMillis(500))
                       .click()
                       .perform();

                System.out.println(
                        "✅ PIECE MOVED");

                sleep(5000);

                // =================================
                // CHECK GAME OVER
                // =================================

                List<WebElement> gameOver =

                        driver.findElements(
                         By.xpath(
                          "//*[contains(text(),'Checkmate')"
                        + " or contains(text(),'Winner')"
                        + " or contains(text(),'Game Over')]"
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
                        "⚠️ MOVE FAILED");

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

            closeGameUsingYourWorkingLogic();

            sleep(3000);

            closeBrowser();
        }

        catch (Exception e) {

            closeBrowser();
        }
    }
}