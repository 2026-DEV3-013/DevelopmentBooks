package com.kata.developmentbooks.domain;

import java.math.BigDecimal;

public class PriceCalculator {

    private static final BigDecimal UNIT_PRICE = new BigDecimal("50");

    public BigDecimal priceOf(Basket basket) {
        if (basket.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal fullPrice = UNIT_PRICE.multiply(BigDecimal.valueOf(basket.numberOfBooks()));
        return Discount.forDifferentTitles(basket.numberOfDifferentTitles()).applyTo(fullPrice);
    }
}
