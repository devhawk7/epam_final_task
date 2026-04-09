package com.saucedemo.factory;

import com.saucedemo.enums.Browser;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.util.logging.Logger;

public class BrowserFactory {
    private static final Logger logger = Logger.getLogger(BrowserFactory.class.getName());
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    public static void initDriver(Browser browser, boolean headless) {
        if (driverThreadLocal.get() != null) {
            logger.info("WebDriver already initialized for this thread");
            return;
        }

        WebDriver driver;

        switch (browser) {
            case CHROME:
                driver = createChromeDriver(headless);
                break;
            case FIREFOX:
                driver = createFirefoxDriver(headless);
                break;
            case EDGE:
                driver = createEdgeDriver(headless);
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driverThreadLocal.set(driver);
        logger.info("WebDriver initialized for " + browser.getBrowserName() + " in " +
                (headless ? "headless" : "normal") + " mode");
    }

    private static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless");
            options.addArguments("--disable-extension");
            options.addArguments("--disable-popup-blocking");
        }
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        return new ChromeDriver(options);
    }
    private static WebDriver createFirefoxDriver(boolean headless) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("--headless");
        }
        return new FirefoxDriver(options);
    }
    private static WebDriver createEdgeDriver(boolean headless) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless");
        }
        return new EdgeDriver(options);
    }

    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new RuntimeException("WebDriver not initialized. Call initDriver() first.");
        }
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
            logger.info("WebDriver closed and removed from ThreadLocal");
        }
    }

    public static void resetDriver() {
        driverThreadLocal.remove();
        logger.info("WebDriver ThreadLocal reset");
    }
}
