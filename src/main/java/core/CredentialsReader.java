package core;

import java.io.InputStream;
import java.util.Properties;

public class CredentialsReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream is = CredentialsReader.class
                .getClassLoader()
                .getResourceAsStream("user.properties")) {
            properties.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Cannot load credentials.properties", e);
        }
    }

    public static String getProperty(String key) {
        return System.getProperty(key, properties.getProperty(key));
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
