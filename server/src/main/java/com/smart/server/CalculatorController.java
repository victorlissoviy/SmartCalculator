package com.smart.server;

import com.smart.calculator.RationalNumber;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** HTTP API for submitting rational operands and an arithmetic operation. */
@RestController
@RequestMapping("/api/calculations")
public class CalculatorController {
    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    /** Returns the result of the operation described by the JSON request body. */
    @PostMapping
    public CalculationResponse calculate(@Valid @RequestBody CalculationRequest request) {
        RationalNumber result = calculatorService.calculate(request.operation(), request.left(), request.right());
        return new CalculationResponse(result.toString());
    }
}