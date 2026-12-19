package com.smart.server;

import com.smart.calculator.Calculator;
import org.springframework.stereotype.Service;

/** Maps API operations to the corresponding dependency-free calculator methods. */
@Service
final class CalculatorService {
    private final Calculator calculator;

    CalculatorService(Calculator calculator) {
        this.calculator = calculator;
    }

    int calculate(Operation operation, int left, int right) {
        return switch (operation) {
            case ADD -> calculator.add(left, right);
            case SUBTRACT -> calculator.subtract(left, right);
            case MULTIPLY -> calculator.multiply(left, right);
            case DIVIDE -> calculator.divide(left, right);
        };
    }
}