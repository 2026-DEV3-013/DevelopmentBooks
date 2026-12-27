package com.kata.developmentbooks.api;

import com.kata.developmentbooks.domain.InvalidBasketException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
class ApiExceptionHandler {

    private static final String INVALID_BASKET = "Invalid basket";

    @ExceptionHandler(InvalidBasketException.class)
    ProblemDetail handleInvalidBasket(InvalidBasketException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
        problem.setTitle(INVALID_BASKET);
        return problem;
    }
}
