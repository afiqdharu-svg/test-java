package com.juaracoding.Tugasday6.driver;

public interface WebDriver {
    void get(String url);

    void sendKeys(String locator, String value);

    void click(String locator);

    String getText(String locator);

    void quit();
}