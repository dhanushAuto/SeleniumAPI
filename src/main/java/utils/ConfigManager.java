package utils;

/**
 * Utility class for configuration management
 */
public class ConfigManager {

    private static ConfigManager instance;

    private ConfigManager() {
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    public String getProperty(String key) {
        return ConfigReader.getProperties(key);
    }

    public String getProperty(String key, String defaultValue) {
        String value = ConfigReader.getProperties(key);
        return value != null ? value : defaultValue;
    }

    public int getIntProperty(String key) {
        String value = ConfigReader.getProperties(key);
        return value != null ? Integer.parseInt(value) : 0;
    }

    public int getIntProperty(String key, int defaultValue) {
        String value = ConfigReader.getProperties(key);
        return value != null ? Integer.parseInt(value) : defaultValue;
    }

    public boolean getBooleanProperty(String key) {
        String value = ConfigReader.getProperties(key);
        return value != null && Boolean.parseBoolean(value);
    }

    public boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = ConfigReader.getProperties(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }

    public void printAllProperties() {
        System.out.println("Configuration Properties:");
        // This would require modification of ConfigReader to expose all properties
    }
}

