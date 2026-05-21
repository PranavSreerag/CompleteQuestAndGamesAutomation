package pages;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BaseTest;

public class ChessPage extends BaseTest {

    WebDriver driver;

    public ChessPage(WebDriver driver) {

        this.driver = driver;
        BaseTest.driver = driver;
    }

    // =========================================
    // LOCATORS
    // =========================================

    By board =
            By.className("chess-board");

    By squares =
            By.className("chess-square");

    By movablePieces =
            By.cssSelector(
             ".white-piece.movable-piece"
            );

    // =========================================
    // PLAY RANDOM CHESS MOVES
    // =========================================

    public void playChessGame() {

        try {

            System.out.println(
                    "♟️ STARTING CHESS AUTOMATION");

            Random random =
                    new Random();

            // PLAY 30 MOVES

            for (int move = 1;
                 move <= 30;
                 move++) {

                sleep(3000);

                // =============================
                // GET MOVABLE PIECES
                // =============================

                List<WebElement> pieces =

                        driver.findElements(
                         movablePieces
                        );

                if (pieces.size() == 0) {

                    System.out.println(
                            "🏁 NO MOVABLE PIECES");

                    break;
                }

                // =============================
                // PICK RANDOM PIECE
                // =============================

                WebElement selectedPiece =

                        pieces.get(
                         random.nextInt(
                          pieces.size()
                         )
                        );

                scrollIntoView(selectedPiece);

                jsClick(selectedPiece);

                sleep(1500);

                // =============================
                // FIND POSSIBLE MOVES
                // =============================

                List<WebElement> possibleMoves =

                        driver.findElements(
                         By.cssSelector(
                          ".chess-square.highlight, " +
                          ".chess-square.possible-move, " +
                          ".chess-square.valid-move"
                         )
                        );

                // =================================
                // FALLBACK
                // =================================

                if (possibleMoves.size() == 0) {

                    possibleMoves =
                            driver.findElements(
                             squares
                            );
                }

                // =============================
                // PICK RANDOM TARGET
                // =============================

                WebElement targetSquare =

                        possibleMoves.get(
                         random.nextInt(
                          possibleMoves.size()
                         )
                        );

                scrollIntoView(targetSquare);

                sleep(1000);

                jsClick(targetSquare);

                System.out.println(
                        "♟️ MOVE "
                        + move
                        + " COMPLETED");

                // =============================
                // WAIT FOR COMPUTER MOVE
                // =============================

                sleep(4000);
            }

            System.out.println(
                    "✅ CHESS GAME COMPLETED");
        }

        catch (Exception e) {

            System.out.println(
                    "❌ CHESS PLAY ERROR : "
                    + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}
