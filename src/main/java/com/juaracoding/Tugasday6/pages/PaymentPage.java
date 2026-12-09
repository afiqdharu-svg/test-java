package com.juaracoding.Tugasday6.pages;

import com.juaracoding.Tugasday6.base.BasePage;
import com.juaracoding.Tugasday6.constants.FrameworkConstants;
import com.juaracoding.Tugasday6.driver.WebDriver;
import com.juaracoding.Tugasday6.interfaces.Discountable;
import com.juaracoding.Tugasday6.utils.CurrencyUtils;

public class PaymentPage extends BasePage implements Discountable {

    private String voucherInput = "input#voucher";
    private String applyButton = "button#apply-voucher";
    private String payNowButton = "button#pay-now";

    private double discountRate = 0.0;

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void applyVoucher(String voucherCode) {
        driver.sendKeys(voucherInput, voucherCode);
        driver.click(applyButton);

        if (FrameworkConstants.VALID_VOUCHER.equals(voucherCode)) {
            discountRate = FrameworkConstants.VALID_VOUCHER_RATE; // JUARA20 -> 20%
            System.out.println("[Voucher] '" + voucherCode + "' valid: diskon 20%");
        } else {
            discountRate = 0.0; // kode lain -> 0%
            System.out.println("[Voucher] '" + voucherCode + "' tidak dikenal: diskon 0%");
        }
    }

    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal * discountRate;
    }

    public void processPayment(double finalAmount) {
        System.out.println("[Payment] Total yang dibayar: " + CurrencyUtils.formatRupiah(finalAmount));
        driver.click(payNowButton);
    }

    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Payment Page ditampilkan ...");
        return true;
    }
}