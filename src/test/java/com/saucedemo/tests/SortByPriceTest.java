package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.config.TestDataReader;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.InventoryPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Sorting by Price Tests")
public class SortByPriceTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private static final String USERNAME = TestDataReader.getUsername();
    private static final String PASSWORD = TestDataReader.getPassword();

    private void performLogin() {
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        loginPage.login(USERNAME, PASSWORD);
        logger.info("Logged in successfully with username: " + USERNAME);
    }

    @Test
    @DisplayName("Verify items are sorted by Price (Low to High)")
    public void testPriceLowToHigh() {
        logger.info("Starting test: testPriceLowToHigh");

        performLogin();

        inventoryPage.selectSortOption("lohi");

        List<Double> actualPrices = inventoryPage.getItemPrices();
        logger.info("Actual prices count: " + actualPrices.size());

        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        expectedPrices.sort(Comparator.naturalOrder());

        assertEquals(expectedPrices, actualPrices, "Prices should be sorted from low to high");

        logger.info("PASS: Prices sorted correctly from low to high");
        for (Double price : actualPrices) {
            logger.info("  - $" + price);
        }
    }

    @Test
    @DisplayName("Verify items are sorted by Price (High to Low)")
    public void testPriceHighToLow() {
        logger.info("Starting test: testPriceHighToLow");

        performLogin();

        inventoryPage.selectSortOption("hilo");

        List<Double> actualPrices = inventoryPage.getItemPrices();
        logger.info("Actual prices count: " + actualPrices.size());

        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        expectedPrices.sort(Comparator.reverseOrder());

        assertEquals(expectedPrices, actualPrices, "Prices should be sorted from high to low");

        logger.info("PASS: Prices sorted correctly from high to low");
        for (Double price : actualPrices) {
            logger.info("  - $" + price);
        }
    }
}
