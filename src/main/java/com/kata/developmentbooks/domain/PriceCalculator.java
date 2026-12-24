package com.kata.developmentbooks.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PriceCalculator {

    private static final BigDecimal UNIT_PRICE = new BigDecimal("50");

    public BigDecimal priceOf(Basket basket) {
        return groupIntoSets(basket).stream()
                .map(this::priceOfSet)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private List<Integer> groupIntoSets(Basket basket) {
        List<Integer> remainingCopies = List.copyOf(basket.quantities().values());
        List<Integer> setSizes = new ArrayList<>();
        while (!remainingCopies.isEmpty()) {
            setSizes.add(remainingCopies.size());
            remainingCopies = remainingCopies.stream()
                    .map(copies -> copies - 1)
                    .filter(copies -> copies > 0)
                    .toList();
        }
        return setSizes;
    }

    private BigDecimal priceOfSet(int differentTitles) {
        BigDecimal fullPrice = UNIT_PRICE.multiply(BigDecimal.valueOf(differentTitles));
        return Discount.forDifferentTitles(differentTitles).applyTo(fullPrice);
    }
}
