package com.kata.developmentbooks.domain;

import java.math.BigDecimal;

public class PriceCalculator {

    private static final BigDecimal UNIT_PRICE = new BigDecimal("50");

    public BigDecimal priceOf(Basket basket) {
        BigDecimal fullPrice = UNIT_PRICE.multiply(BigDecimal.valueOf(basket.numberOfBooks()));
        if (basket.numberOfDifferentTitles() == 2) {
            return fullPrice.multiply(new BigDecimal("0.95"));
        }
        return fullPrice;
    }
}
