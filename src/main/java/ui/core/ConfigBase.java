package ui.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigBase {
    protected static Properties loadProperties(String fileName) {
        Properties properties = new Properties();

        try (InputStream input = ConfigBase.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new RuntimeException("File not found: " + fileName);
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load " + fileName, e);
        }

        return properties;
    }
}