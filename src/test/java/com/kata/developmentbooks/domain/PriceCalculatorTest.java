package com.kata.developmentbooks.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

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

    @ParameterizedTest(name = "{0} different books cost {1} euros")
    @CsvSource({
            "3, 135",
            "4, 160",
            "5, 187.50"
    })
    void three_to_five_different_books_get_increasing_discounts(int differentTitles, String expectedPrice) {
        Basket basket = basketOfDifferentBooks(differentTitles);

        BigDecimal price = calculator.priceOf(basket);

        // 3 books: 150 minus 10%, 4 books: 200 minus 20%, 5 books: 250 minus 25%
        assertThat(price).isEqualByComparingTo(expectedPrice);
    }

    private static Basket basketOfDifferentBooks(int differentTitles) {
        Map<Book, Integer> oneCopyOfEach = Arrays.stream(Book.values())
                .limit(differentTitles)
                .collect(Collectors.toMap(Function.identity(), book -> 1));
        return new Basket(oneCopyOfEach);
    }
}
