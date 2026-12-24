package com.kata.developmentbooks.domain;

import java.util.Map;

public record Basket(Map<Book, Integer> quantities) {

    public Basket {
        quantities = Map.copyOf(quantities);
    }

    public static Basket empty() {
        return new Basket(Map.of());
    }

    public boolean isEmpty() {
        return quantities.isEmpty();
    }

    public int numberOfBooks() {
        return quantities.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public int numberOfDifferentTitles() {
        return quantities.size();
    }
}
