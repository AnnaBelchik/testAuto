package ui.core;

import java.util.Properties;

public class CredentialsReader extends ConfigBase {
    private static final Properties properties = loadProperties("user.properties");

    private static String getProperty(String key) {
        String fromSystem = System.getProperty(key);
        if (fromSystem != null && !fromSystem.isBlank()) {
            return fromSystem;
        }

        return properties.getProperty(key);
    }

    public static String getUsername() {
        return getProperty("username");
    }

    public static String getPassword() {
        return getProperty("password");
    }

    public static String getInvalidUsername() {
        return getProperty("usernameInvalid");
    }

    public static String getInvalidPassword() {
        return getProperty("passwordInvalid");
    }
}
