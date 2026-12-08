package ua.khai.calc.api;

/**
 * Множення. Інтерфейс проєктує тімлід, реалізує розробник.
 */
@FunctionalInterface
public interface Multiplication {
    /**
     * Обчислює a * b.
     */
    double multiply(double a, double b);
}
