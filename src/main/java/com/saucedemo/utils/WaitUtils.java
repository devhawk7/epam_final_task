package com.saucedemo.utils;

import com.saucedemo.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.logging.Logger;

public class WaitUtils {
    private static final Logger logger = Logger.getLogger(WaitUtils.class.getName());
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        int timeout = ConfigReader.getTimeout();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    public WebElement waitForClickable(By locator) {
        logger.info("Waiting for element to be clickable: " + locator);
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForVisible(By locator) {
        logger.info("Waiting for element to be visible: " + locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public List<WebElement> waitForAllVisible(By locator) {
        logger.info("Waiting for all elements to be visible: " + locator);
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public WebElement waitForPresence(By locator) {
        logger.info("Waiting for element presence: " + locator);
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }


    public List<WebElement> waitForAllPresence(By locator) {
        logger.info("Waiting for all elements presence: " + locator);
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }


    public boolean waitForInvisible(By locator) {
        logger.info("Waiting for element to be invisible: " + locator);
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public <T> T waitForCondition(com.saucedemo.utils.CustomExpectedCondition<T> condition, String message) {
        logger.info("Waiting for custom condition: " + message);
        return wait.until(condition.getCondition());
    }
}
