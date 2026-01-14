package core;

import com.codeborne.selenide.Configuration;

public class BrowserConfiguration {
    public void configureBrowser(String browserName,
                                 boolean headless,
                                 String remoteUrl) {

        Configuration.browser =
                (browserName == null || browserName.isEmpty())
                        ? "chrome"
                        : browserName;

        Configuration.headless = headless;

        if (remoteUrl != null && !remoteUrl.isEmpty()) {
            Configuration.remote = remoteUrl;
        }
    }
}

