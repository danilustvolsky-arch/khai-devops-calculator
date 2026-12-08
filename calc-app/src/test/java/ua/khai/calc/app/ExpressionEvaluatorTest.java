package ua.khai.calc.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ua.khai.calc.core.ScientificCalculator;

class ExpressionEvaluatorTest {

    private final ExpressionEvaluator ev = new ExpressionEvaluator(new ScientificCalculator());

    @ParameterizedTest(name = "\"{0}\" = {1}")
    @CsvSource(delimiter = '|', value = {
        "2 + 3 | 5", "10 - 4 | 6", "6 * 7 | 42", "10 / 4 | 2.5", "2 ^ 10 | 1024",
        "sqrt 16 | 4", "sin 30 | 0.5", "cos 60 | 0.5", "fact 5 | 120", "1,5 + 1 | 2.5",
        "200 % 15 | 30", "80 % 12,5 | 10"})
    void evaluatesThroughInterfaces(String expr, double expected) {
        assertEquals(expected, ev.evaluate(expr), 1e-9);
    }

    @Test
    void unknownOperation() {
        assertThrows(IllegalArgumentException.class, () -> ev.evaluate("5 & 2"));
    }

    @Test
    void notANumber() {
        assertThrows(IllegalArgumentException.class, () -> ev.evaluate("abc + 1"));
    }

    @Test
    void divisionByZeroPropagates() {
        assertThrows(ArithmeticException.class, () -> ev.evaluate("1 / 0"));
    }
}
