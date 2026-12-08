package ua.khai.calc.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ua.khai.calc.api.EngineeringCalculator;

class ScientificCalculatorTest {

    private static final double EPS = 1e-9;
    private final EngineeringCalculator calc = new ScientificCalculator();

    @Test
    void power() {
        assertEquals(1024, calc.power(2, 10), EPS);
        assertEquals(0.5, calc.power(2, -1), EPS);
    }

    @Test
    void sqrt() {
        assertEquals(4, calc.sqrt(16), EPS);
        assertThrows(ArithmeticException.class, () -> calc.sqrt(-1));
    }

    @Test
    void ln() {
        assertEquals(1, calc.ln(Math.E), EPS);
        assertThrows(ArithmeticException.class, () -> calc.ln(0));
    }

    @Test
    void trigonometryInDegrees() {
        assertEquals(0.5, calc.sinDeg(30), EPS);
        assertEquals(0.5, calc.cosDeg(60), EPS);
        assertEquals(1, calc.sinDeg(90), EPS);
    }

    @Test
    void factorial() {
        assertEquals(1, calc.factorial(0));
        assertEquals(120, calc.factorial(5));
        assertEquals(2432902008176640000L, calc.factorial(20));
        assertThrows(ArithmeticException.class, () -> calc.factorial(-1));
    }

    @Test
    @DisplayName("Факторіал 21 не вміщується в long — має бути ArithmeticException, а не переповнення")
    void factorialOverflow() {
        assertThrows(ArithmeticException.class, () -> calc.factorial(21));
    }

    @Test
    @DisplayName("Інженерний калькулятор успадковує базові операції")
    void basicOperationsAvailable() {
        assertEquals(6, calc.multiply(2, 3), EPS);
    }
}
