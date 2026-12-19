package com.smart.server;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** JSON request body for {@code POST /api/calculations}, with operands represented as strings. */
public record CalculationRequest(
        @NotNull Operation operation,
        @NotBlank String left,
        @NotBlank String right
) {
}