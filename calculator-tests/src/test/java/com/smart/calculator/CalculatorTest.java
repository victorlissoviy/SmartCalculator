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

    @Test
    void addsRationalNumbersExactly() {
        assertEquals("5/6", calculator.add(rational(1, 2), rational(1, 3)).toString());
    }

    @Test
    void subtractsRationalNumbersExactly() {
        assertEquals("1/6", calculator.subtract(rational(1, 2), rational(1, 3)).toString());
    }

    @Test
    void multipliesRationalNumbersExactly() {
        assertEquals("3/10", calculator.multiply(rational(1, 2), rational(3, 5)).toString());
    }

    @Test
    void dividesRationalNumbersExactly() {
        assertEquals("2/3", calculator.divide(rational(1, 2), rational(3, 4)).toString());
    }

    @Test
    void dividingRationalNumberByZeroThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(rational(1, 2), rational(0, 1)));
    }

    private RationalNumber rational(long numerator, long denominator) {
        return new RationalNumber(java.math.BigInteger.valueOf(numerator), java.math.BigInteger.valueOf(denominator));
    }
}