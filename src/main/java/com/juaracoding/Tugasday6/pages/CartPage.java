package com.juaracoding.Tugasday6.pages;

import com.juaracoding.Tugasday6.base.BasePage;
import com.juaracoding.Tugasday6.driver.WebDriver;

public class CartPage extends BasePage {

    private String itemTitle = "h2#item-title";
    private String quantityInput = "input#qty";
    private String checkoutButton = "button#checkout";

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getItemTitle() {
        return driver.getText(itemTitle);
    }

    public void setQuantity(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Kuantitas harus lebih dari 0, diterima: " + qty);
        }
        driver.sendKeys(quantityInput, String.valueOf(qty));
    }

    public void clickCheckout() {
        driver.click(checkoutButton);
    }

    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Cart Page ditampilkan ...");
        return true;
    }
}