package com.kata.developmentbooks.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BasketTest {

    @ParameterizedTest(name = "{0} copies are rejected")
    @ValueSource(ints = {0, -1, 1001})
    void quantities_outside_1_to_1000_are_rejected(int copies) {
        assertThatThrownBy(() -> new Basket(Map.of(Book.CLEAN_CODE, copies)))
                .isInstanceOf(InvalidBasketException.class)
                .hasMessageContainingAll("CLEAN_CODE", "between 1 and 1000");
    }

    @ParameterizedTest(name = "{0} copies are accepted")
    @ValueSource(ints = {1, 1000})
    void quantities_from_1_to_1000_are_accepted(int copies) {
        assertThatCode(() -> new Basket(Map.of(Book.CLEAN_CODE, copies)))
                .doesNotThrowAnyException();
    }
}
