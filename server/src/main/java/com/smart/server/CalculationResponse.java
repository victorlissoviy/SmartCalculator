package com.smart.server;

/** JSON response containing the exact result as an integer or reduced fraction string. */
public record CalculationResponse(String result) {
}