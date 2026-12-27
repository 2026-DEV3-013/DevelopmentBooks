package com.kata.developmentbooks.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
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

    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = {
            "{\"books\": {\"CLEAN_CODE\": 0}}",
            "{\"books\": {\"CLEAN_CODE\": null}}",
            "{}"
    })
    void invalid_baskets_return_400_with_a_problem_detail(String invalidBasket) throws Exception {
        mockMvc.perform(post(PRICE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidBasket))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.title").value("Invalid basket"))
                .andExpect(jsonPath("$.detail").isNotEmpty());
    }

    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = {
            "{\"books\": {\"HARRY_POTTER\": 1}}",
            "{\"books\": ",
            "{\"books\": {\"CLEAN_CODE\": 1.5}}",
            "{\"books\": {\"CLEAN_CODE\": 1, \"CLEAN_CODE\": 2}}"
    })
    void malformed_requests_return_400_with_a_problem_detail(String malformedRequest) throws Exception {
        mockMvc.perform(post(PRICE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(malformedRequest))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.title").value("Malformed request"))
                .andExpect(jsonPath("$.detail").isNotEmpty());
    }
}
