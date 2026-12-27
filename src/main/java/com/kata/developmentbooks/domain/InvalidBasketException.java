package com.kata.developmentbooks.domain;

public class InvalidBasketException extends RuntimeException {

    public InvalidBasketException(String message) {
        super(message);
    }
}
