package com.juaracoding.Tugasday6.base;

import com.juaracoding.Tugasday6.driver.WebDriver;

public abstract class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public abstract boolean isDisplayed();
}