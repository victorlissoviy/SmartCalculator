package com.smart.calculator;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/**
 * An immutable rational number represented as a reduced numerator and denominator.
 *
 * <p>The denominator is always positive, and arbitrary-precision integers prevent
 * arithmetic overflow.</p>
 */
public final class RationalNumber {
    private final BigInteger numerator;
    private final BigInteger denominator;

    /** Creates a rational number and reduces it to its canonical form. */
    public RationalNumber(BigInteger numerator, BigInteger denominator) {
        Objects.requireNonNull(numerator, "numerator");
        Objects.requireNonNull(denominator, "denominator");
        if (denominator.signum() == 0) {
            throw new ArithmeticException("Denominator must not be zero.");
        }

        BigInteger normalizedNumerator = numerator;
        BigInteger normalizedDenominator = denominator;
        if (normalizedDenominator.signum() < 0) {
            normalizedNumerator = normalizedNumerator.negate();
            normalizedDenominator = normalizedDenominator.negate();
        }

        BigInteger greatestCommonDivisor = normalizedNumerator.gcd(normalizedDenominator);
        this.numerator = normalizedNumerator.divide(greatestCommonDivisor);
        this.denominator = normalizedDenominator.divide(greatestCommonDivisor);
    }

    /** Creates a rational number from two {@code long} values. */
    public static RationalNumber of(long numerator, long denominator) {
        return new RationalNumber(BigInteger.valueOf(numerator), BigInteger.valueOf(denominator));
    }

    /**
     * Parses an integer, decimal, or {@code numerator/denominator} representation exactly.
     *
     * @throws IllegalArgumentException if the value is malformed or its denominator is zero
     */
    public static RationalNumber parse(String value) {
        Objects.requireNonNull(value, "value");
        String normalizedValue = value.trim();
        if (normalizedValue.isEmpty()) {
            throw new IllegalArgumentException("A rational number must not be empty.");
        }

        int slashIndex = normalizedValue.indexOf('/');
        if (slashIndex >= 0) {
            return parseFraction(normalizedValue, slashIndex);
        }
        return parseDecimal(normalizedValue);
    }

    /** Returns the reduced numerator. */
    public BigInteger numerator() {
        return numerator;
    }

    /** Returns the positive reduced denominator. */
    public BigInteger denominator() {
        return denominator;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RationalNumber rationalNumber)) {
            return false;
        }
        return numerator.equals(rationalNumber.numerator)
                && denominator.equals(rationalNumber.denominator);
    }

    @Override
    public int hashCode() {
        return 31 * numerator.hashCode() + denominator.hashCode();
    }

    /** Returns this value as an integer or a reduced fraction. */
    @Override
    public String toString() {
        if (denominator.equals(BigInteger.ONE)) {
            return numerator.toString();
        }
        return numerator + "/" + denominator;
    }

    private static RationalNumber parseFraction(String value, int slashIndex) {
        if (slashIndex != value.lastIndexOf('/')) {
            throw new IllegalArgumentException("A fraction must contain exactly one slash.");
        }

        try {
            BigInteger numerator = new BigInteger(value.substring(0, slashIndex).trim());
            BigInteger denominator = new BigInteger(value.substring(slashIndex + 1).trim());
            if (denominator.signum() == 0) {
                throw new IllegalArgumentException("A fraction denominator must not be zero.");
            }
            return new RationalNumber(numerator, denominator);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Invalid fraction: " + value, exception);
        }
    }

    private static RationalNumber parseDecimal(String value) {
        try {
            BigDecimal decimal = new BigDecimal(value);
            BigInteger numerator = decimal.unscaledValue();
            int scale = decimal.scale();
            if (scale < 0) {
                numerator = numerator.multiply(BigInteger.TEN.pow(-scale));
                return new RationalNumber(numerator, BigInteger.ONE);
            }
            return new RationalNumber(numerator, BigInteger.TEN.pow(scale));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Invalid rational number: " + value, exception);
        }
    }
}