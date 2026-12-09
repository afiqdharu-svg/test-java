package com.juaracoding.Tugasday6.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DateTimeUtils {

    private DateTimeUtils() {
        throw new UnsupportedOperationException("Utility class tidak boleh diinstansiasi!");
    }

    public static String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }

    public static String getUniqueTestEmail(String prefix) {
        return prefix + "_" + getCurrentTimestamp() + "@juaracoding.com";
    }
}