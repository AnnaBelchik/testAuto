package tests;

import com.codeborne.selenide.Configuration;
import core.Config;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class BaseTest {
    @BeforeMethod
    public void setUp() {
        Configuration.browser = Config.getBrowser();
        Configuration.headless = Config.isHeadless();

        open("https://www.saucedemo.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeWebDriver();
    }
}
