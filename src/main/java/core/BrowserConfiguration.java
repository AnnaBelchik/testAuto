package core;

import com.codeborne.selenide.Configuration;

public class BrowserConfiguration {
    public void configureBrowser() {
        Configuration.browser = Config.getBrowser();
        Configuration.headless = Config.isHeadless();

        if (Configuration.browser == null || Configuration.browser.isEmpty()) {
            Configuration.browser = "chrome";
        }
        String remoteUrl = Config.getRemote();
        if (remoteUrl != null && !remoteUrl.isEmpty()) {
            Configuration.remote = remoteUrl;
        }
    }
}
