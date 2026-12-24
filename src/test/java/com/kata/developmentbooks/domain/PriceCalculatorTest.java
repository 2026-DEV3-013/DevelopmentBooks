package com.kata.developmentbooks.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void an_empty_basket_costs_nothing() {
        BigDecimal price = calculator.priceOf(Basket.empty());

        assertThat(price).isEqualByComparingTo(BigDecimal.ZERO);
    }
}