package tests;

import core.BrowserConfiguration;
import org.testng.annotations.*;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class BaseTest {
    BrowserConfiguration browserConfiguration = new BrowserConfiguration();


    @Parameters({"browser", "headless"})
    @BeforeTest
    public void setUp(@Optional("chrome") String browser,
                      @Optional("true") boolean headless) {

        String remoteUrl = "http://localhost:4444";

        browserConfiguration.configureBrowser(
                browser,
                headless,
                remoteUrl
        );
    }

    @BeforeMethod
    public void openSite() {
        open("https://www.saucedemo.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeWebDriver();
    }
}
