package com.kata.developmentbooks.domain;

import java.math.BigDecimal;

public class PriceCalculator {

    private static final BigDecimal UNIT_PRICE = new BigDecimal("50");
    private final SetGrouping setGrouping = new SetGrouping();

    public BigDecimal priceOf(Basket basket) {
        return setGrouping.groupIntoSets(basket).stream()
                .map(this::priceOfSet)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


    private BigDecimal priceOfSet(int differentTitles) {
        BigDecimal fullPrice = UNIT_PRICE.multiply(BigDecimal.valueOf(differentTitles));
        return Discount.forDifferentTitles(differentTitles).applyTo(fullPrice);
    }
}
