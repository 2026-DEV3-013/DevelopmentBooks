package com.kata.developmentbooks.domain;

import java.math.BigDecimal;

public class PriceCalculator {

    private static final BigDecimal UNIT_PRICE = new BigDecimal("50");

    public BigDecimal priceOf(Basket basket) {
        BigDecimal fullPrice = UNIT_PRICE.multiply(BigDecimal.valueOf(basket.numberOfBooks()));
        BigDecimal rate = switch (basket.numberOfDifferentTitles()) {
            case 2 -> new BigDecimal("0.95");
            case 3 -> new BigDecimal("0.90");
            case 4 -> new BigDecimal("0.80");
            case 5 -> new BigDecimal("0.75");
            default -> BigDecimal.ONE;
        };
        return fullPrice.multiply(rate);
    }
}
