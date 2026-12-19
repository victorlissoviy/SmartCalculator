package com.smart.server;

import jakarta.validation.constraints.NotNull;

/** JSON request body for {@code POST /api/calculations}. */
public record CalculationRequest(
        @NotNull Operation operation,
        @NotNull Integer left,
        @NotNull Integer right
) {
}