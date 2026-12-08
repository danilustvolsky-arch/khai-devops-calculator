package ua.khai.calc.app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ResultFormatterTest {

    @Test
    void removesFloatingPointNoise() {
        assertEquals("0.5", ResultFormatter.format(Math.sin(Math.toRadians(30))));
        assertEquals("0.3", ResultFormatter.format(0.1 + 0.2));
    }

    @Test
    void stripsTrailingZeros() {
        assertEquals("5", ResultFormatter.format(5.0));
        assertEquals("2.5", ResultFormatter.format(2.5));
        assertEquals("0", ResultFormatter.format(-0.0));
    }
}
