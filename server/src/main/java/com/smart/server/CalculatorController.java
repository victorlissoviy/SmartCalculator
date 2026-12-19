package com.smart.server;

import com.smart.calculator.Calculator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** HTTP API for submitting two integer operands and an arithmetic operation. */
@RestController
@RequestMapping("/api/calculations")
public class CalculatorController {
    private final Calculator calculator;

    public CalculatorController(Calculator calculator) {
        this.calculator = calculator;
    }

    /** Returns the result of the operation described by the JSON request body. */
    @PostMapping
    public CalculationResponse calculate(@RequestBody CalculationRequest request) {
        int result = switch (request.operation()) {
            case ADD -> calculator.add(request.left(), request.right());
            case SUBTRACT -> calculator.subtract(request.left(), request.right());
            case MULTIPLY -> calculator.multiply(request.left(), request.right());
            case DIVIDE -> calculator.divide(request.left(), request.right());
        };
        return new CalculationResponse(result);
    }

    /** Request payload for {@code POST /api/calculations}. */
    public record CalculationRequest(Operation operation, int left, int right) {
    }

    /** JSON response containing the calculated integer result. */
    public record CalculationResponse(int result) {
    }

    /** Operations supported by the calculator API. */
    public enum Operation {
        ADD,
        SUBTRACT,
        MULTIPLY,
        DIVIDE
    }
}