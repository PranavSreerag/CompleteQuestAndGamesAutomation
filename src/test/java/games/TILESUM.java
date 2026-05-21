package games;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;

public class TILESUM extends BaseTest {

    // =====================================
    // SETUP
    // =====================================

    @BeforeClass
    public void initialize() {

        setup();

        // AUTO LOGIN USING SAVED PROFILE
        openWebsite(
          "https://quega-staging.ashontech.in/home"
        );

        sleep(500);
    }

    // =====================================
    // TILESUM AUTOMATION
    // =====================================

    @Test(priority = 1)
    public void runTileSum() {

        try {

            System.out.println(
                    "================================");

            System.out.println(
                    "🎮 STARTING TILESUM");

            System.out.println(
                    "================================");

            // =========================
            // OPEN GAMES TAB
            // =========================

            click(
             By.xpath(
              "(//button[@aria-label='Games'])[1]"
             )
            );

            sleep(300);

            // =========================
            // SCROLL DOWN
            // =========================

            scrollDown();

            sleep(200);

            // =========================
            // SELECT TILESUM
            // =========================

            WebElement tileSum =
                    driver.findElement(
                     By.xpath(
                      "(//div[contains(text(),'TileSum')])[1]"
                     )
                    );

            scrollIntoView(tileSum);

            sleep(200);

            jsClick(tileSum);

            System.out.println(
                    "✅ TILESUM selected");

            // =========================
            // WAIT FOR GAME PAGE
            // =========================

            waitForURLContains("game");

            sleep(300);

            // =========================
            // SCROLL DOWN
            // =========================

            scrollDown();

            sleep(200);

            // =========================
            // CLICK START
            // =========================

            WebElement startButton =
                    driver.findElement(
                     By.xpath(
                      "(//button[normalize-space()='Start'])[1]"
                     )
                    );

            jsClick(startButton);

            System.out.println(
                    "▶️ START button clicked");

            sleep(200);

            // =========================
            // FOCUS BODY
            // =========================

            WebElement body =
                    driver.findElement(
                     By.tagName("body")
                    );

            body.click();

            // =========================
            // GAME LOOP
            // =========================

            for (int i = 0; i < 100; i++) {

                System.out.println(
                        "\n========== MOVE "
                        + (i + 1)
                        + " ==========");

                printBoardState();

                // SIMPLE STRATEGY
                // DOWN -> RIGHT

                if (i % 2 == 0) {

                    body.sendKeys(
                            Keys.ARROW_DOWN);

                    System.out.println(
                            "⬇️ DOWN");

                }

                else {

                    body.sendKeys(
                            Keys.ARROW_RIGHT);

                    System.out.println(
                            "➡️ RIGHT");
                }

                sleep(100);

                // =====================
                // CHECK GAME OVER
                // =====================

                List<WebElement> gameOver =

                        driver.findElements(
                         By.xpath(
                          "//*[contains(text(),'Game Over')]"
                         )
                        );

                if (!gameOver.isEmpty()) {

                    System.out.println(
                            "❌ GAME OVER");

                    break;
                }
            }

            System.out.println(
                    "✅ TILESUM completed");

        }

        catch (Exception e) {

            System.out.println(
                    "❌ ERROR: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }

    // =====================================
    // PRINT BOARD STATE
    // =====================================

    public void printBoardState() {

        try {

            List<WebElement> tiles =

                    driver.findElements(
                     By.className("tile")
                    );

            if (tiles.isEmpty()) {

                System.out.println(
                        "⚠️ No tiles found");

                return;
            }

            for (WebElement tile : tiles) {

                String value =
                        tile.getText();

                String classes =
                        tile.getAttribute("class");

                if (value == null
                        || value.isEmpty()) {

                    continue;
                }

                String position = "unknown";

                for (String cls :
                        classes.split(" ")) {

                    if (cls.startsWith(
                            "tile-position-")) {

                        position =
                                cls.replace(
                                 "tile-position-",
                                 ""
                                );

                        break;
                    }
                }

                System.out.println(
                        "Tile ["
                        + value
                        + "] at Position ["
                        + position
                        + "]");
            }

        }

        catch (Exception e) {

            System.out.println(
                    "⚠️ Could not read board");
        }
    }
}