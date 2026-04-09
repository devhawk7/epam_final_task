package com.saucedemo.utils;

import org.openqa.selenium.support.ui.ExpectedCondition;

@FunctionalInterface
public interface CustomExpectedCondition<T> {
    ExpectedCondition<T> getCondition();
}
