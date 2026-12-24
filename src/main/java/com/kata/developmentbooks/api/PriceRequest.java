package com.kata.developmentbooks.api;

import com.kata.developmentbooks.domain.Book;

import java.util.Map;

record PriceRequest(Map<Book, Integer> books) {
}
