package tests;

import base.BaseTest;

public class SaveSessionTest extends BaseTest {

    public static void main(String[] args) {

        SaveSessionTest test =
                new SaveSessionTest();

        test.setup();

        test.openWebsite(
                "https://quega-staging.ashontech.in/home");

        System.out.println(
                "Login manually now...");

        test.sleep(40000);

        test.saveSession();

        test.closeBrowser();
    }
}