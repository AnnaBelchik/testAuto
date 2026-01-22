package ui.core;

import com.codeborne.selenide.Configuration;

public class BrowserConfiguration {
    public void configureBrowser() {
        Configuration.browser = Config.getBrowser();
        Configuration.headless = Config.isHeadless();
        Configuration.timeout = 15000;
        Configuration.screenshots = true;
        Configuration.savePageSource = true;

        if (Config.isRemote()) {
            Configuration.remote = Config.getRemote();
        }
    }
}