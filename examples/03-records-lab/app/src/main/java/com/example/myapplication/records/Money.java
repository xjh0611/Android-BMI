package com.example.myapplication.records;

import java.math.BigDecimal;

/** Money is stored as integer cents. "0.1 + 0.2" floating-point errors are avoided. */
public final class Money {
    private Money() { }

    public static long parsePositiveCents(String input) {
        String value = input == null ? "" : input.trim();
        if (!value.matches("[0-9]+(\\.[0-9]{1,2})?")) {
            throw new IllegalArgumentException("Use a positive amount with at most 2 decimals.");
        }
        try {
            long cents = new BigDecimal(value).movePointRight(2).longValueExact();
            if (cents <= 0) throw new IllegalArgumentException("Amount must be positive.");
            return cents;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Amount is too large.", e);
        }
    }

    public static String format(long cents) {
        return BigDecimal.valueOf(cents, 2).toPlainString();
    }
}
