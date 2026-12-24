package com.kata.developmentbooks.api;

import com.kata.developmentbooks.domain.Basket;
import com.kata.developmentbooks.domain.PriceCalculator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/baskets")
class BasketPricingController {

    private final PriceCalculator priceCalculator;

    BasketPricingController(PriceCalculator priceCalculator) {
        this.priceCalculator = priceCalculator;
    }

    @PostMapping("/price")
    PriceResponse price(@RequestBody PriceRequest request) {
        Basket basket = new Basket(request.books());
        return new PriceResponse(priceCalculator.priceOf(basket));
    }
}
