package com.saucedemo.config;

import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Logger;

public class TestDataReader {
    private static final Logger logger = Logger.getLogger(TestDataReader.class.getName());
    private static final String TEST_DATA_FILE = "testdata.properties";
    private static final Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (InputStream input = TestDataReader.class.getClassLoader().getResourceAsStream(TEST_DATA_FILE)) {
            if (input == null) {
                logger.warning("Test data file not found: " + TEST_DATA_FILE + ". Using defaults.");
                setDefaults();
            } else {
                properties.load(input);
                logger.info("Successfully loaded test data from: " + TEST_DATA_FILE);
            }
        } catch (Exception e) {
            logger.warning("Error loading test data file: " + e.getMessage());
            setDefaults();
        }
    }

    private static void setDefaults() {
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
            logger.warning("Test data property not found: " + key);
            return "";
        }
        return value;
    }

    public static String getUsername() {
        return getProperty("login.username");
    }

    public static String getPassword() {
        return getProperty("login.password");
    }
}
