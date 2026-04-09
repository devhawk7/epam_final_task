package com.saucedemo.config;

import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Logger;

public class ConfigReader {
    private static final Logger logger = Logger.getLogger(ConfigReader.class.getName());
    private static final String CONFIG_FILE = "config.properties";
    private static final Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                logger.warning("Config file not found: " + CONFIG_FILE + ". Using defaults.");
                setDefaults();
            } else {
                properties.load(input);
                logger.info("Successfully loaded properties from: " + CONFIG_FILE);
            }
        } catch (Exception e) {
            logger.warning("Error loading properties file: " + e.getMessage());
            setDefaults();
        }
    }

    private static void setDefaults() {
        properties.setProperty("baseUrl", "https://www.saucedemo.com");
        properties.setProperty("browser", "chrome");
        properties.setProperty("headless", "true");
        properties.setProperty("timeout", "10");
        properties.setProperty("login.username", "standard_user");
        properties.setProperty("login.password", "secret_sauce");
    }

    public static String getProperty(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null) {
            logger.info("Using system property: " + key + " = " + systemValue);
            return systemValue;
        }
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warning("Property not found: " + key);
            return "";
        }
        return value;
    }

    public static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value.isEmpty() ? defaultValue : value;
    }

    public static String getBaseUrl() {
        return getProperty("baseUrl", "https://www.saucedemo.com");
    }

    public static String getBrowser() {
        return getProperty("browser", "chrome");
    }

    public static boolean isHeadless() {
        String value = getProperty("headless", "true");
        return Boolean.parseBoolean(value);
    }

    public static int getTimeout() {
        try {
            return Integer.parseInt(getProperty("timeout", "10"));
        } catch (NumberFormatException e) {
            logger.warning("Invalid timeout value, using default 10");
            return 10;
        }
    }

}
