package com.juaracoding.Tugasday6.interfaces;

public interface Discountable {
    void applyVoucher(String voucherCode);

    double calculateDiscount(double subtotal);
}