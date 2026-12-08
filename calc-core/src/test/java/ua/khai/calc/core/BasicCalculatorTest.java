package ua.khai.calc.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ua.khai.calc.api.Calculator;

class BasicCalculatorTest {

    private static final double EPS = 1e-9;
    private final Calculator calc = new BasicCalculator();

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({"2, 3, 5", "-1, 1, 0", "0.1, 0.2, 0.3", "1e10, 1, 10000000001"})
    void add(double a, double b, double expected) {
        assertEquals(expected, calc.add(a, b), EPS);
    }

    @ParameterizedTest(name = "{0} - {1} = {2}")
    @CsvSource({"5, 3, 2", "3, 5, -2", "0, 0, 0"})
    void subtract(double a, double b, double expected) {
        assertEquals(expected, calc.subtract(a, b), EPS);
    }

    @ParameterizedTest(name = "{0} * {1} = {2}")
    @CsvSource({"4, 2.5, 10", "-3, 3, -9", "7, 0, 0"})
    void multiply(double a, double b, double expected) {
        assertEquals(expected, calc.multiply(a, b), EPS);
    }

    @ParameterizedTest(name = "{0} / {1} = {2}")
    @CsvSource({"10, 4, 2.5", "-9, 3, -3", "0, 5, 0"})
    void divide(double a, double b, double expected) {
        assertEquals(expected, calc.divide(a, b), EPS);
    }

    @Test
    @DisplayName("Ділення на нуль кидає ArithmeticException (контракт інтерфейсу Division)")
    void divideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(1, 0));
    }
}
