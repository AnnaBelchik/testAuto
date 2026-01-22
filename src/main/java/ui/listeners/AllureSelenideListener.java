package ui.listeners;

import com.codeborne.selenide.Screenshots;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Attachment;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;

public class AllureSelenideListener extends AllureTestNg {

    @Override
    public void onTestFailure(ITestResult result) {
        attachScreenshot();
        attachPageSource();
        super.onTestFailure(result);
    }

    @Attachment(value = "Screenshot", type = "image/png")
    public byte[] attachScreenshot() {
        try {
            return Screenshots.getLastScreenshot() != null
                    ? Files.readAllBytes(Screenshots.getLastScreenshot().toPath())
                    : new byte[0];
        } catch (IOException e) {
            return new byte[0];
        }
    }

    @Attachment(value = "Page source", type = "text/html")
    public String attachPageSource() {
        return WebDriverRunner.source();
    }
}