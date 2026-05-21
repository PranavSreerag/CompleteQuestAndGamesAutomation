package games;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;

public class CarromTest extends BaseTest {

    @Test
    public void runCarromGame() {

        setup();

        openWebsite(
         "https://quega-staging.ashontech.in/game?id=40f2c7f4-4ea7-4e4f-b9a7-ef554e0c7770&name=TileSum&category=Number&image=https%3A%2F%2Fpub-65f0aff28a204d298c72f8f40bca6179.r2.dev%2FGames_Thumbnail%2F40f2c7f4-4ea7-4e4f-b9a7-ef554e0c7770-1773757466005.webp"
        );

        click(By.xpath("//button[contains(text(),'Games')]"));

        sleep(2000);

        click(By.xpath("//h3[contains(text(),'Carrom')]"));

        sleep(2000);

        click(By.xpath("//button[contains(text(),'Start')]"));

        sleep(15000);

        closeBrowser();
    }
}