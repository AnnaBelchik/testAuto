package ui.core;

import com.codeborne.selenide.Configuration;

public class BrowserConfiguration {
    public void configureBrowser() {
        Configuration.browser = Config.getBrowser();
        Configuration.headless = Config.isHeadless();
        Configuration.timeout = 15000;

        if (Config.isRemote()) {
            Configuration.remote = Config.getRemote();
        }
    }
}