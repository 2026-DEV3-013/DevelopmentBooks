package com.kata.developmentbooks.api;

import com.kata.developmentbooks.domain.InvalidBasketException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
class ApiExceptionHandler {

    private static final String INVALID_BASKET = "Invalid basket";
    private static final String MALFORMED_REQUEST = "Malformed request";
    private static final String MALFORMED_REQUEST_DETAIL =
            "The request body must be valid JSON listing known books with whole quantities, each book only once";

    @ExceptionHandler(InvalidBasketException.class)
    ProblemDetail handleInvalidBasket(InvalidBasketException exception) {
        return badRequest(INVALID_BASKET, exception.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ProblemDetail handleMalformedRequest() {
        return badRequest(MALFORMED_REQUEST, MALFORMED_REQUEST_DETAIL);
    }

    private ProblemDetail badRequest(String title, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail);
        problem.setTitle(title);
        return problem;
    }
}
