package ui.core;

import java.util.Properties;

public class Config extends ConfigBase {
    private static final Properties properties =
            loadProperties("selenide.properties");

    public static String getBrowser() {
        return properties.getProperty("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless"));
    }

    public static String getRemote() {
        return System.getProperty("remote",
                properties.getProperty("remote"));
    }

    public static boolean isRemote() {
        return getRemote() != null && !getRemote().isEmpty();
    }
}