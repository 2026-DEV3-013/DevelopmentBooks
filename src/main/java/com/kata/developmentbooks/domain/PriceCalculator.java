package com.kata.developmentbooks.domain;

import java.math.BigDecimal;

public class PriceCalculator {

    private  static final BigDecimal UNIT_PRICE = new BigDecimal("50");
    public BigDecimal priceOf(Basket basket) {

        if (basket.quantities().isEmpty()) {
            return BigDecimal.ZERO;
        }
        return UNIT_PRICE;
    }
}
