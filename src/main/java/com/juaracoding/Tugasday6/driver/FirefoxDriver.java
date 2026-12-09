package com.juaracoding.Tugasday6.driver;

public class FirefoxDriver implements WebDriver {

    @Override
    public void get(String url) {
        System.out.println("[Firefox] Navigasi ke URL: " + url);
    }

    @Override
    public void sendKeys(String locator, String value) {
        System.out.println("[Firefox] Mengetik '" + value + "' pada elemen [" + locator + "]");
    }

    @Override
    public void click(String locator) {
        System.out.println("[Firefox] Mengklik elemen [" + locator + "]");
    }

    @Override
    public String getText(String locator) {
        if (locator.contains("item-title")) {
            return "Laptop Juara Pro 14";
        }
        return "Dashboard Utama Perbankan";
    }

    @Override
    public void quit() {
        System.out.println("[Firefox] Menutup sesi browser Firefox.");
    }
}