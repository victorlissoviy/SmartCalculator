package com.smart.calculator;

/**
 * Provides basic integer arithmetic operations.
 *
 * <p>Arithmetic follows Java {@code int} semantics, including integer division and overflow.</p>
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
}