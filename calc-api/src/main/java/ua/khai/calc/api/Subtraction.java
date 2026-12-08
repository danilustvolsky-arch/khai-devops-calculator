package ua.khai.calc.api;

/**
 * Віднімання. Інтерфейс проєктує тімлід, реалізує розробник.
 */
@FunctionalInterface
public interface Subtraction {
    /**
     * Обчислює a - b.
     */
    double subtract(double a, double b);
}
