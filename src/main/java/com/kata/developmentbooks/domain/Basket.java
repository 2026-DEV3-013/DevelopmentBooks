package com.kata.developmentbooks.domain;

import java.util.Map;

public record Basket(Map<Book, Integer> quantities) {

    private static final int MIN_COPIES = 1;
    private static final int MAX_COPIES = 1000;

    public Basket {
        if (quantities == null) {
            throw new InvalidBasketException("A basket must give a quantity for each book");
        }
        quantities.forEach(Basket::checkCopies);
        quantities = Map.copyOf(quantities);
    }

    public static Basket empty() {
        return new Basket(Map.of());
    }

    private static void checkCopies(Book book, Integer copies) {
        if (copies == null ||copies < MIN_COPIES || copies > MAX_COPIES) {
            throw new InvalidBasketException(
                    book + " must have between " + MIN_COPIES + " and " + MAX_COPIES + " copies, got " + copies);
        }
    }

}
