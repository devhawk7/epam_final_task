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

@DisplayName("Sorting by Name Tests")
public class SortByNameTest extends BaseTest {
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
    @DisplayName("Verify items are sorted by Name (A to Z)")
    public void testNameAtoZ() {
        logger.info("Starting test: testNameAtoZ");
        performLogin();
        inventoryPage.selectSortOption("az");

        List<String> actualItems = inventoryPage.getItemNames();
        logger.info("Actual items count: " + actualItems.size());

        List<String> expectedItems = new ArrayList<>(actualItems);
        expectedItems.sort(Comparator.naturalOrder());

        assertEquals(expectedItems, actualItems, "Items should be sorted from A to Z");
        logger.info("PASS: Items sorted correctly from A to Z");
        for (String item : actualItems) {
            logger.info("  - " + item);
        }
    }

    @Test
    @DisplayName("Verify items are sorted by Name (Z to A)")
    public void testNameZtoA() {
        logger.info("Starting test: testNameZtoA");

        performLogin();

        inventoryPage.selectSortOption("za");

        List<String> actualItems = inventoryPage.getItemNames();
        logger.info("Actual items count: " + actualItems.size());

        List<String> expectedItems = new ArrayList<>(actualItems);
        expectedItems.sort(Comparator.reverseOrder());

        assertEquals(expectedItems, actualItems, "Items should be sorted from Z to A");

        logger.info("PASS: Items sorted correctly from Z to A");
        for (String item : actualItems) {
            logger.info("  - " + item);
        }
    }
}
