package com.smart.server;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Converts arithmetic failures into client errors instead of server errors. */
@RestControllerAdvice
class CalculatorExceptionHandler {
    @ExceptionHandler(ArithmeticException.class)
    ResponseEntity<ProblemDetail> handleArithmeticException() {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Division by zero is not allowed.");
        return ResponseEntity.badRequest().body(problem);
    }
}