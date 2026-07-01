package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Utility class for reading configuration properties from config.properties file
 */
@SuppressWarnings("unused")
public class ConfigReader {

    private static Properties properties;

    static {
        loadProperties();
    }

    /**
     * Load properties from config.properties file
     */
    private static void loadProperties() {
        properties = new Properties();
        try {
            String configPath = "src/test/resources/config.properties";
            FileInputStream fileInputStream = new FileInputStream(configPath);
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            LoggerUtils.error("Error loading config.properties", e);
        }
    }

    /**
     * Get property value by key
     *
     * @param key the property key
     * @return the property value or null if not found
     */
    public static String getProperties(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get property value by key with default value
     *
     * @param key          the property key
     * @param defaultValue the default value if key not found
     * @return the property value or defaultValue
     */
    public static String getProperties(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Reload properties from file
     */
    public static void reload() {
        loadProperties();
    }

    /**
     * Print all properties (for debugging)
     */
    public static void printAllProperties() {
        properties.forEach((key, value) -> System.out.println(key + " = " + value));
    }
}

