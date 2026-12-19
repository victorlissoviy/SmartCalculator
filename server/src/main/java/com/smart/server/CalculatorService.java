package com.smart.server;

import com.smart.calculator.Calculator;
import com.smart.calculator.RationalNumber;
import org.springframework.stereotype.Service;

/** Maps API operations to the corresponding dependency-free calculator methods. */
@Service
final class CalculatorService {
    private final Calculator calculator;

    CalculatorService(Calculator calculator) {
        this.calculator = calculator;
    }

    RationalNumber calculate(Operation operation, String left, String right) {
        RationalNumber rationalLeft = RationalNumber.parse(left);
        RationalNumber rationalRight = RationalNumber.parse(right);
        return switch (operation) {
            case ADD -> calculator.add(rationalLeft, rationalRight);
            case SUBTRACT -> calculator.subtract(rationalLeft, rationalRight);
            case MULTIPLY -> calculator.multiply(rationalLeft, rationalRight);
            case DIVIDE -> calculator.divide(rationalLeft, rationalRight);
        };
    }
}