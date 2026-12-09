package com.juaracoding.Tugasday6;

import com.juaracoding.Tugasday6.base.BaseTest;
import com.juaracoding.Tugasday6.tests.CheckoutTest;

public class MainSuiteRunner {
    public static void main(String[] args) {
        CheckoutTest checkout = new CheckoutTest();
        checkout.testCheckoutWithVoucher();
        checkout.testCheckoutWithInvalidVoucher();
        BaseTest.printSuiteExecutionReport();
    }
}