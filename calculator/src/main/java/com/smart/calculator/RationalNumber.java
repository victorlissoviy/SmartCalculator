package com.smart.calculator;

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

    /** Returns the reduced numerator. */
    public BigInteger numerator() {
        return numerator;
    }

    /** Returns the positive reduced denominator. */
    public BigInteger denominator() {
        return denominator;
    }

    /** Returns this value as an integer or a reduced fraction. */
    @Override
    public String toString() {
        if (denominator.equals(BigInteger.ONE)) {
            return numerator.toString();
        }
        return numerator + "/" + denominator;
    }
}