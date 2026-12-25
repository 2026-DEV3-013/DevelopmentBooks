package com.kata.developmentbooks.domain;

import java.math.BigDecimal;

enum Discount {

    NO_DISCOUNT(1, 0),
    PAIR(2, 5),
    TRIO(3, 10),
    QUARTET(4, 20),
    FULL_SERIES(5, 25);

    private static final BigDecimal HUNDRED_PERCENT = BigDecimal.valueOf(100);

    private final int differentTitles;
    private final int percentage;

    Discount(int differentTitles, int percentage) {
        this.differentTitles = differentTitles;
        this.percentage = percentage;
    }

    static Discount forDifferentTitles(int differentTitles) {
        for (Discount discount : values()) {
            if (discount.differentTitles == differentTitles) {
                return discount;
            }
        }
        throw new IllegalArgumentException("No discount for " + differentTitles + " different titles");
    }

    BigDecimal applyTo(BigDecimal price) {
        BigDecimal remainingPercentage = HUNDRED_PERCENT.subtract(BigDecimal.valueOf(percentage));
        return price.multiply(remainingPercentage).divide(HUNDRED_PERCENT);
    }

    int differentTitles() {
        return differentTitles;
    }
}
