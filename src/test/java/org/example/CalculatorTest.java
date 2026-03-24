package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void shouldAddNumbers() {
        double result = calculator.calculate(8, 4, Operation.ADD);

        assertEquals(12, result);
    }

    @Test
    void shouldSubtractNumbers() {
        double result = calculator.calculate(8, 4, Operation.SUBTRACT);

        assertEquals(4, result);
    }

    @Test
    void shouldMultiplyNumbers() {
        double result = calculator.calculate(8, 4, Operation.MULTIPLY);

        assertEquals(32, result);
    }

    @Test
    void shouldDivideNumbers() {
        double result = calculator.calculate(8, 4, Operation.DIVIDE);

        assertEquals(2, result);
    }

    @Test
    void shouldDetectDivisionByZero() {
        assertTrue(calculator.isDivisionByZero(Operation.DIVIDE, 0));
    }
}
