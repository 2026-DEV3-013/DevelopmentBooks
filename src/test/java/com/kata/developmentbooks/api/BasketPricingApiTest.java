package com.kata.developmentbooks.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BasketPricingApiTest {

    private static final String PRICE_URL = "/api/v1/baskets/price";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void pricing_an_empty_basket_returns_zero() throws Exception {
        mockMvc.perform(post(PRICE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"books": {}}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(0));
    }
}