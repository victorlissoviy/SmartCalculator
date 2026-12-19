package com.smart.server;

/** JSON request body for {@code POST /api/calculations}. */
public record CalculationRequest(Operation operation, int left, int right) {
}