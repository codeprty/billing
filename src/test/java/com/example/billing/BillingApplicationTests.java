package com.example.billing;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BillingApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void acceptsGpay() throws Exception {
        mockMvc.perform(post("/api/billing/pay").param("paymentMode", "gpay"))
                .andExpect(status().isOk());
    }

    @Test
    void rejectsUnknownMode() throws Exception {
        mockMvc.perform(post("/api/billing/pay").param("paymentMode", "cash"))
                .andExpect(status().isBadRequest());
    }
}