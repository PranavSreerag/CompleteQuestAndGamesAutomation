package pages;

import org.openqa.selenium.By;

import base.BaseTest;

public class LoginPage extends BaseTest {

    By googleLogin = By.xpath("//button[contains(text(),'Google')]");

    public void clickGoogleLogin() {

        click(googleLogin);
    }
}
