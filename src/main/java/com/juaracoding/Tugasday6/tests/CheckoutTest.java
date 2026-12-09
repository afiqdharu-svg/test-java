package com.juaracoding.Tugasday6.tests;

import com.juaracoding.Tugasday6.base.BaseTest;
import com.juaracoding.Tugasday6.constants.FrameworkConstants;
import com.juaracoding.Tugasday6.pages.CartPage;
import com.juaracoding.Tugasday6.pages.PaymentPage;
import com.juaracoding.Tugasday6.utils.CurrencyUtils;

public class CheckoutTest extends BaseTest {

    private static final double UNIT_PRICE = 15_000_000.0;

    public CheckoutTest() {
        super(FrameworkConstants.BROWSER_CHROME, FrameworkConstants.SHOP_URL);
    }

    public void testCheckoutWithVoucher() {
        setUp();
        System.out.println("  > EKSEKUSI: TC-CHK-01 (Checkout dengan Voucher JUARA20)");

        CartPage cartPage = new CartPage(driver);
        boolean cartLoaded = cartPage.isDisplayed();
        System.out.println("[Cart] Item: " + cartPage.getItemTitle());
        int qty = 2;
        cartPage.setQuantity(qty);
        cartPage.clickCheckout();

        PaymentPage paymentPage = new PaymentPage(driver);
        boolean paymentLoaded = paymentPage.isDisplayed();

        double subtotal = UNIT_PRICE * qty;
        paymentPage.applyVoucher("JUARA20");
        double discount = paymentPage.calculateDiscount(subtotal);
        double finalAmount = subtotal - discount;

        System.out.println("[Harga] Subtotal : " + CurrencyUtils.formatRupiah(subtotal));
        System.out.println("[Harga] Diskon   : " + CurrencyUtils.formatRupiah(discount));
        System.out.println("[Harga] Total    : " + CurrencyUtils.formatRupiah(finalAmount));

        double expectedFinal = subtotal * 0.80;
        boolean priceCorrect = finalAmount < subtotal
                && Math.abs(finalAmount - expectedFinal) < 0.001;

        paymentPage.processPayment(finalAmount);

        boolean isPass = cartLoaded && paymentLoaded && priceCorrect;
        recordTestResult(isPass, "TC-CHK-01", "Checkout dengan Voucher JUARA20");
        tearDown();
    }

    public void testCheckoutWithInvalidVoucher() {
        setUp();
        System.out.println("  > EKSEKUSI: TC-CHK-02 (Voucher Tidak Valid)");

        CartPage cartPage = new CartPage(driver);
        cartPage.setQuantity(1);
        cartPage.clickCheckout();

        PaymentPage paymentPage = new PaymentPage(driver);
        double subtotal = UNIT_PRICE;
        paymentPage.applyVoucher("PROMOASAL");
        double discount = paymentPage.calculateDiscount(subtotal);

        boolean isPass = discount == 0.0;
        paymentPage.processPayment(subtotal - discount);
        recordTestResult(isPass, "TC-CHK-02", "Voucher Tidak Valid = Diskon 0%");
        tearDown();
    }

    public static void main(String[] args) {
        CheckoutTest test = new CheckoutTest();
        test.testCheckoutWithVoucher();
        test.testCheckoutWithInvalidVoucher();
        printSuiteExecutionReport();
    }
}