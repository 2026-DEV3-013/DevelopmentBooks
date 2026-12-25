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

    @ParameterizedTest(name = "{0} different books cost {1} euros")
    @CsvSource({
            "2, 95",
            "3, 135",
            "4, 160",
            "5, 187.50"
    })
    void different_books_get_increasing_discounts(int differentTitles, String expectedPrice) {
        Basket basket = basketOfDifferentBooks(differentTitles);

        BigDecimal price = calculator.priceOf(basket);

        // 2 books: 100 minus 5%, 3 books: 150 minus 10%, 4 books: 200 minus 20%, 5 books: 250 minus 25%
        assertThat(price).isEqualByComparingTo(expectedPrice);
    }

    @Test
    void duplicates_are_priced_in_a_separate_set() {
        Basket basket = new Basket(Map.of(Book.CLEAN_CODE, 2, Book.CLEAN_ARCHITECTURE, 1));

        BigDecimal price = calculator.priceOf(basket);

        // a set of 2 different books (95) + the remaining copy alone (50)
        assertThat(price).isEqualByComparingTo("145");
    }

    @Test
    void two_sets_of_four_are_cheaper_than_five_plus_three() {
        Basket basket = new Basket(Map.of(
                Book.CLEAN_CODE, 2,
                Book.THE_CLEAN_CODER, 2,
                Book.CLEAN_ARCHITECTURE, 2,
                Book.TEST_DRIVEN_DEVELOPMENT_BY_EXAMPLE, 1,
                Book.WORKING_EFFECTIVELY_WITH_LEGACY_CODE, 1));

        BigDecimal price = calculator.priceOf(basket);

        // sets of 5 + 3 = 187.50 + 135 = 322.50, but two sets of 4 = 160 + 160 = 320
        assertThat(price).isEqualByComparingTo("320");
    }

    @Test
    void several_five_and_three_pairs_are_all_rebalanced() {
        Basket basket = new Basket(Map.of(
                Book.CLEAN_CODE, 4,
                Book.THE_CLEAN_CODER, 4,
                Book.CLEAN_ARCHITECTURE, 4,
                Book.TEST_DRIVEN_DEVELOPMENT_BY_EXAMPLE, 2,
                Book.WORKING_EFFECTIVELY_WITH_LEGACY_CODE, 2));

        BigDecimal price = calculator.priceOf(basket);

        // the 5 + 5 + 3 + 3 sets become 4 + 4 + 4 + 4 = 4 x 160 = 640
        assertThat(price).isEqualByComparingTo("640");
    }

    private static Basket basketOfDifferentBooks(int differentTitles) {
        Map<Book, Integer> oneCopyOfEach = Arrays.stream(Book.values())
                .limit(differentTitles)
                .collect(Collectors.toMap(Function.identity(), book -> 1));
        return new Basket(oneCopyOfEach);
    }
}
