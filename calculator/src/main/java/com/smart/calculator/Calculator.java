package com.smart.calculator;

import java.math.BigInteger;

/**
 * Provides basic integer and rational arithmetic operations.
 *
 * <p>Integer overloads follow Java {@code int} semantics; rational overloads are exact and use
 * arbitrary-precision integers.</p>
 */
public class Calculator {
    /** Returns the sum of two integers. */
    public int add(int left, int right) {
        return left + right;
    }

    /** Returns the difference of two integers. */
    public int subtract(int left, int right) {
        return left - right;
    }

    /** Returns the product of two integers. */
    public int multiply(int left, int right) {
        return left * right;
    }

    /**
     * Divides one integer by another using integer division.
     *
     * @throws ArithmeticException if {@code divisor} is zero
     */
    public int divide(int dividend, int divisor) {
        return dividend / divisor;
    }

    /** Returns the exact sum of two rational numbers. */
    public RationalNumber add(RationalNumber left, RationalNumber right) {
        BigInteger numerator = left.numerator().multiply(right.denominator())
                .add(right.numerator().multiply(left.denominator()));
        BigInteger denominator = left.denominator().multiply(right.denominator());
        return new RationalNumber(numerator, denominator);
    }

    /** Returns the exact difference of two rational numbers. */
    public RationalNumber subtract(RationalNumber left, RationalNumber right) {
        BigInteger numerator = left.numerator().multiply(right.denominator())
                .subtract(right.numerator().multiply(left.denominator()));
        BigInteger denominator = left.denominator().multiply(right.denominator());
        return new RationalNumber(numerator, denominator);
    }

    /** Returns the exact product of two rational numbers. */
    public RationalNumber multiply(RationalNumber left, RationalNumber right) {
        BigInteger numerator = left.numerator().multiply(right.numerator());
        BigInteger denominator = left.denominator().multiply(right.denominator());
        return new RationalNumber(numerator, denominator);
    }

    /**
     * Divides one rational number by another exactly.
     *
     * @throws ArithmeticException if {@code divisor} is zero
     */
    public RationalNumber divide(RationalNumber dividend, RationalNumber divisor) {
        BigInteger numerator = dividend.numerator().multiply(divisor.denominator());
        BigInteger denominator = dividend.denominator().multiply(divisor.numerator());
        return new RationalNumber(numerator, denominator);
    }
}