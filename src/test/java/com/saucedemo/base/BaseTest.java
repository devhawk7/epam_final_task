package com.saucedemo.base;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.enums.Browser;
import com.saucedemo.factory.BrowserFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import java.util.logging.Logger;

public class BaseTest {
    protected static final Logger logger = Logger.getLogger(BaseTest.class.getName());
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        try {
            String browserName = ConfigReader.getBrowser();
            Browser browser = Browser.fromString(browserName);
            boolean headless = ConfigReader.isHeadless();

            BrowserFactory.initDriver(browser, headless);
            driver = BrowserFactory.getDriver();
            String baseUrl = ConfigReader.getBaseUrl();
            driver.get(baseUrl);
            logger.info("Navigated to: " + baseUrl);

            maximizeWindow();
        } catch (Exception e) {
            logger.severe("Failed to initialize driver: " + e.getMessage());
            throw e;
        }
    }

    @AfterEach
    public void tearDown() {
        try {
            BrowserFactory.quitDriver();
            logger.info("WebDriver closed successfully");
        } catch (Exception e) {
            logger.warning("Error while closing driver: " + e.getMessage());
        }
    }

    protected void maximizeWindow() {
        try {
            driver.manage().window().maximize();
            logger.info("Window maximized");
        } catch (Exception e) {
            logger.warning("Failed to maximize window: " + e.getMessage());
        }
    }
}
