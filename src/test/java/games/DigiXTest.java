package games;

import base.BaseTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.util.List;

public class DigiXTest extends BaseTest {

    int[][] board = new int[9][9];

    @Test
    public void runDigiXGame() {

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
                    "✅ DIGIX TEST STARTED"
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
            // OPEN DIGIX
            // =====================================

            WebElement digiX = waitForVisibility(

                    By.xpath(
                     "//*[contains(text(),'DigiX') or contains(text(),'Digix')]"
                    )
            );

            scrollIntoView(digiX);

            sleep(2000);

            jsClick(digiX);

            System.out.println(
                    "✅ DigiX Opened"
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
            // READ BOARD
            // =====================================

            readSudokuBoard();

            System.out.println(
                    "✅ Board Read Successfully"
            );

            // =====================================
            // SOLVE SUDOKU
            // =====================================

            if (solveSudoku(board)) {

                System.out.println(
                        "✅ Sudoku Solved"
                );

                fillSudokuBoard();
            }

            else {

                System.out.println(
                        "❌ Could Not Solve Sudoku"
                );
            }

            sleep(10000);

        }

        catch (Exception e) {

            System.out.println(
                    "❌ ERROR : " + e.getMessage()
            );

            e.printStackTrace();
        }

        finally {

            closeBrowser();
        }
    }

    // =========================================
    // READ BOARD
    // =========================================

    public void readSudokuBoard() {

        List<WebElement> rows = driver.findElements(

                By.cssSelector(".sudoku-row")
        );

        for (int i = 0; i < 9; i++) {

            List<WebElement> cells = rows.get(i)
                    .findElements(By.cssSelector(".sudoku-cell"));

            for (int j = 0; j < 9; j++) {

                String value = cells.get(j).getText().trim();

                if (value.isEmpty()) {

                    board[i][j] = 0;
                }

                else {

                    board[i][j] = Integer.parseInt(value);
                }

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }

    // =========================================
    // SUDOKU SOLVER
    // =========================================

    public boolean solveSudoku(int[][] board) {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (board[row][col] == 0) {

                    for (int number = 1; number <= 9; number++) {

                        if (isSafe(board, row, col, number)) {

                            board[row][col] = number;

                            if (solveSudoku(board)) {

                                return true;
                            }

                            else {

                                board[row][col] = 0;
                            }
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    // =========================================
    // CHECK SAFE
    // =========================================

    public boolean isSafe(
            int[][] board,
            int row,
            int col,
            int number
    ) {

        // ROW CHECK

        for (int i = 0; i < 9; i++) {

            if (board[row][i] == number) {

                return false;
            }
        }

        // COLUMN CHECK

        for (int i = 0; i < 9; i++) {

            if (board[i][col] == number) {

                return false;
            }
        }

        // 3x3 GRID CHECK

        int boxRow = row - row % 3;
        int boxCol = col - col % 3;

        for (int i = boxRow; i < boxRow + 3; i++) {

            for (int j = boxCol; j < boxCol + 3; j++) {

                if (board[i][j] == number) {

                    return false;
                }
            }
        }

        return true;
    }

 // =========================================
 // FILL SUDOKU BOARD
 // =========================================

 public void fillSudokuBoard() {

     List<WebElement> rows = driver.findElements(

             By.cssSelector(".sudoku-row")
     );

     // BODY FOR KEYBOARD INPUT

     WebElement body =
             driver.findElement(By.tagName("body"));

     for (int i = 0; i < 9; i++) {

         List<WebElement> cells = rows.get(i)
                 .findElements(By.cssSelector(".sudoku-cell"));

         for (int j = 0; j < 9; j++) {

             WebElement cell = cells.get(j);

             String currentValue =
                     cell.getText().trim();

             // ONLY FILL EMPTY CELLS

             if (currentValue.isEmpty()) {

                 try {

                     // ==========================
                     // CLICK CELL
                     // ==========================

                     scrollIntoView(cell);

                     sleep(300);

                     jsClick(cell);

                     sleep(500);

                     // ==========================
                     // SEND NUMBER USING BODY
                     // ==========================

                     String number =
                             String.valueOf(board[i][j]);

                     body.sendKeys(number);

                     sleep(500);

                     System.out.println(

                             "✅ Filled Row "
                             + i
                             + " Col "
                             + j
                             + " With "
                             + number
                     );

                 }

                 catch (Exception e) {

                     System.out.println(

                             "❌ Could Not Fill Cell ["
                             + i
                             + "]["
                             + j
                             + "]"
                     );
                 }
             }
         }
     }

     System.out.println(
             "✅ Sudoku Automation Completed"
     );
 }

    // =========================================
    // AFTER TEST
    // =========================================

    @AfterTest
    public void afterTest() {

        tearDown();
    }
}