package com.kata.developmentbooks.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void an_empty_basket_costs_nothing() {
        BigDecimal price = calculator.priceOf(Basket.empty());

        assertThat(price).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void a_single_book_costs_unit_price() {
        Basket basket = new Basket(Map.of(Book.CLEAN_CODE, 1));

        BigDecimal price = calculator.priceOf(basket);

        assertThat(price).isEqualByComparingTo("50");
    }

    @Test
    void two_copies_same_book_get_no_discount() {
        Basket basket = new Basket(Map.of(Book.CLEAN_CODE, 2));

        BigDecimal price = calculator.priceOf(basket);

        assertThat(price).isEqualByComparingTo("100");
    }

    @Test
    void two_different_books_get_the_pair_discount() {
        Basket basket = new Basket(Map.of(Book.CLEAN_CODE, 1, Book.THE_CLEAN_CODER, 1));

        BigDecimal price = calculator.priceOf(basket);

        assertThat(price).isEqualByComparingTo("95");
    }
}
