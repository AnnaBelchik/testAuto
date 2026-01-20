package ui.components;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.JavascriptExecutor;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class FooterComponent {

    private final SelenideElement linkedinIcon = $("a[href*='linkedin.com']");

    public void scrollToLinkedinIcon() {
        JavascriptExecutor js = (JavascriptExecutor) getWebDriver();
        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                linkedinIcon
        );
    }

    public void clickLinkedinIcon() {
        linkedinIcon.click();
    }

    public void verifyLinkedinIconVisible() {
        linkedinIcon.shouldBe(visible);
    }
}
