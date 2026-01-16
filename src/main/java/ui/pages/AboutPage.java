package ui.pages;

import static com.codeborne.selenide.Selenide.title;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.testng.Assert.assertEquals;

public class AboutPage {
    public void verifyAboutPageVisible() {
        assertEquals(url(), "https://saucelabs.com/", "About page URL is incorrect");
        assertEquals(title(), "Sauce Labs: Cross Browser Testing, Selenium Testing & Mobile Testing",
                "About page title is incorrect");
    }
}
