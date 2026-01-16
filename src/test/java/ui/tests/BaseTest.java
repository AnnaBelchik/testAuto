package ui.tests;

import ui.core.BrowserConfiguration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class BaseTest {
    BrowserConfiguration browserConfiguration = new BrowserConfiguration();

    @BeforeMethod
    public void setUp() {
        browserConfiguration.configureBrowser();
        open("https://www.saucedemo.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeWebDriver();
    }
}
