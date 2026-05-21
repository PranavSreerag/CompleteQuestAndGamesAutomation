package pages;

import org.openqa.selenium.By;

import base.BaseTest;

public class HomePage extends BaseTest {

    By gamesButton = By.xpath("//button[contains(text(),'Games')]");

    By profileButton = By.xpath("//button[contains(text(),'Profile')]");

    public void openGamesTab() {

        click(gamesButton);
    }

    public void openProfileTab() {

        click(profileButton);
    }
}