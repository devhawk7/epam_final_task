package com.saucedemo.enums;

public enum Browser {
    CHROME("chrome"),
    FIREFOX("firefox"),
    EDGE("edge");

    private final String name;

    Browser(String name) {
        this.name = name;
    }

    public String getBrowserName() {
        return name;
    }

    public static Browser fromString(String browserName) {
        if (browserName == null || browserName.isEmpty()) {
            return CHROME;
        }
        for (Browser browser : Browser.values()) {
            if (browser.name.equalsIgnoreCase(browserName)) {
                return browser;
            }
        }
        throw new IllegalArgumentException("Unsupported browser: " + browserName);
    }
}
