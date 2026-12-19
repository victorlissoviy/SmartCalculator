package com.smart.server;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CalculatorControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void addsNumbers() throws Exception {
        performCalculation("""
                {"operation":"ADD","left":3,"right":4}
                """)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(7));
    }

    @Test
    void subtractsNumbers() throws Exception {
        performCalculation("""
                {"operation":"SUBTRACT","left":7,"right":5}
                """)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(2));
    }

    @Test
    void multipliesNumbers() throws Exception {
        performCalculation("""
                {"operation":"MULTIPLY","left":3,"right":-4}
                """)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(-12));
    }

    @Test
    void dividesNumbersUsingIntegerDivision() throws Exception {
        performCalculation("""
                {"operation":"DIVIDE","left":7,"right":2}
                """)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(3));
    }

    @Test
    void divisionByZeroReturnsBadRequest() throws Exception {
        performCalculation("""
                {"operation":"DIVIDE","left":7,"right":0}
                """)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Division by zero is not allowed."));
    }

    @Test
    void missingOperationReturnsBadRequest() throws Exception {
        performCalculation("""
                {"left":3,"right":4}
                """)
                .andExpect(status().isBadRequest());
    }

    @Test
    void missingOperandReturnsBadRequest() throws Exception {
        performCalculation("""
                {"operation":"ADD","right":4}
                """)
                .andExpect(status().isBadRequest());
    }

    private ResultActions performCalculation(String requestBody) throws Exception {
        return mockMvc.perform(post("/api/calculations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody));
    }
}