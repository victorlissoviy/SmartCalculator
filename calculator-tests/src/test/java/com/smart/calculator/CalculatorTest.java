package com.smart.calculator;

import java.math.BigInteger;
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

    @Test
    void parsesIntegersFractionsAndDecimalsExactly() {
        assertEquals(RationalNumber.of(12, 1), RationalNumber.parse("12"));
        assertEquals(RationalNumber.of(3, 4), RationalNumber.parse("6/8"));
        assertEquals(RationalNumber.of(1, 8), RationalNumber.parse("0.125"));
        assertEquals(RationalNumber.of(-1, 2), RationalNumber.parse("1/-2"));
    }

    @Test
    void rationalNumbersHaveValueEqualityAndConsistentHashCodes() {
        RationalNumber reduced = RationalNumber.of(1, 2);
        RationalNumber unreduced = RationalNumber.of(2, 4);

        assertEquals(reduced, unreduced);
        assertEquals(reduced.hashCode(), unreduced.hashCode());
    }

    @Test
    void rejectsMalformedRationalNumbers() {
        assertThrows(IllegalArgumentException.class, () -> RationalNumber.parse(""));
        assertThrows(IllegalArgumentException.class, () -> RationalNumber.parse("1/0"));
        assertThrows(IllegalArgumentException.class, () -> RationalNumber.parse("1/2/3"));
        assertThrows(IllegalArgumentException.class, () -> RationalNumber.parse("not a number"));
    }

    private RationalNumber rational(long numerator, long denominator) {
        return new RationalNumber(BigInteger.valueOf(numerator), BigInteger.valueOf(denominator));
    }
}