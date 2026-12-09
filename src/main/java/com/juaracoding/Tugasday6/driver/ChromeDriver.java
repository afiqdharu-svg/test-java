package com.juaracoding.Tugasday6.driver;

public class ChromeDriver implements WebDriver {

    @Override
    public void get(String url) {
        System.out.println("[Chrome] Navigasi ke URL: " + url);
    }

    @Override
    public void sendKeys(String locator, String value) {
        System.out.println("[Chrome] Mengetik '" + value + "' pada elemen [" + locator + "]");
    }

    @Override
    public void click(String locator) {
        System.out.println("[Chrome] Mengklik elemen [" + locator + "]");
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
        System.out.println("[Chrome] Menutup sesi browser Chrome.");
    }
}