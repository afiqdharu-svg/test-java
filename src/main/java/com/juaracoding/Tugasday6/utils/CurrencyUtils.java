package com.juaracoding.Tugasday6.utils;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public final class CurrencyUtils {

    private CurrencyUtils() {
        throw new UnsupportedOperationException("Utility class tidak boleh diinstansiasi!");
    }

    private static final DecimalFormat RUPIAH_FORMATTER;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        RUPIAH_FORMATTER = new DecimalFormat("'Rp' #,##0.00", symbols);
    }

    public static String formatRupiah(double amount) {
        return RUPIAH_FORMATTER.format(amount);
    }
}