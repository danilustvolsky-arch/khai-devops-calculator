package ua.khai.calc.core;

import ua.khai.calc.api.EngineeringCalculator;

/**
 * Реалізація інженерного калькулятора (розробник).
 * Базові операції делегуються до {@link BasicCalculator}.
 */
public class ScientificCalculator extends BasicCalculator implements EngineeringCalculator {

    @Override
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double sqrt(double value) {
        if (value < 0) {
            throw new ArithmeticException("Корінь з від'ємного числа: " + value);
        }
        return Math.sqrt(value);
    }

    @Override
    public double ln(double value) {
        if (value <= 0) {
            throw new ArithmeticException("Логарифм визначено лише для x > 0: " + value);
        }
        return Math.log(value);
    }

    @Override
    public double sinDeg(double degrees) {
        return Math.sin(Math.toRadians(degrees));
    }

    @Override
    public double cosDeg(double degrees) {
        return Math.cos(Math.toRadians(degrees));
    }

    @Override
    public long factorial(int n) {
        if (n < 0) {
            throw new ArithmeticException("Факторіал від'ємного числа: " + n);
        }
        if (n > 20) {
            throw new ArithmeticException("Факторіал " + n + " не вміщується в long (максимум 20)");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
