package com.juaracoding.Tugasday6.constants;

public final class FrameworkConstants {

    private FrameworkConstants() {
        throw new UnsupportedOperationException("[ERROR] Constant class tidak boleh diinstansiasi!");
    }

    public static final String BASE_URL = "https://bank.juaracoding.com/login";
    public static final String SHOP_URL = "https://shop.juaracoding.com/cart";
    public static final String FRAMEWORK_NAME = "JuaraCoding SQA Automation Engine 2026";
    public static final String BROWSER_CHROME = "CHROME";
    public static final String BROWSER_FIREFOX = "FIREFOX";
    public static final int IMPLICIT_WAIT_MS = 2000;
    public static final String VALID_VOUCHER = "JUARA20";
    public static final double VALID_VOUCHER_RATE = 0.20;
}