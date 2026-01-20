package ui.core;

import com.codeborne.selenide.Configuration;

public class BrowserConfiguration {
    public void configureBrowser() {
        Configuration.browser = Config.getBrowser();
        Configuration.headless = Config.isHeadless();

        if (Config.isRemote()) {
            Configuration.remote = Config.getRemote();
        }
    }
}