package com.saucedemo.pages;

import com.saucedemo.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class InventoryPage {
    private static final Logger logger = Logger.getLogger(InventoryPage.class.getName());
    private final WebDriver driver;
    private final WaitUtils waitUtils;

    // Locators
    private final By sortDropdown = By.className("product_sort_container");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void selectSortOption(String optionValue) {
        logger.info("Selecting sort option: " + optionValue);
        waitUtils.waitForVisible(sortDropdown);
        WebElement dropdownElement = waitUtils.waitForClickable(sortDropdown);
        Select select = new Select(dropdownElement);
        select.selectByValue(optionValue);

        waitUtils.waitForAllPresence(itemNames);
        waitUtils.waitForAllVisible(itemNames);
        logger.info("Sort option selected and items loaded");
    }

    public List<String> getItemNames() {
        logger.info("Retrieving item names");
        waitUtils.waitForPresence(itemNames);
        List<WebElement> nameElements = waitUtils.waitForAllVisible(itemNames);
        return nameElements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getItemPrices() {
        logger.info("Retrieving item prices");
        waitUtils.waitForPresence(itemPrices);
        List<WebElement> priceElements = waitUtils.waitForAllVisible(itemPrices);
        return priceElements.stream()
                .map(element -> element.getText().replace("$", ""))
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }
}