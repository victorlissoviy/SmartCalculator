package com.smart.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(7, calculator.add(3, 4));
        assertEquals(-1, calculator.add(3, -4));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(2, calculator.subtract(7, 5));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(-12, calculator.multiply(3, -4));
    }

    @Test
    void dividesNumbersUsingIntegerDivision() {
        assertEquals(3, calculator.divide(7, 2));
    }

    @Test
    void divisionByZeroThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(1, 0));
    }
}