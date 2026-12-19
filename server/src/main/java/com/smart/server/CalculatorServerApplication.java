package com.smart.server;

import com.smart.calculator.Calculator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/** Starts the HTTP server and exposes the dependency-free calculator to Spring. */
@SpringBootApplication
public class CalculatorServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(CalculatorServerApplication.class, args);
    }

    @Bean
    Calculator calculator() {
        return new Calculator();
    }
}