package ua.khai.calc.api;

/**
 * Ділення. Інтерфейс проєктує тімлід, реалізує розробник.
 */
@FunctionalInterface
public interface Division {
    /**
     * Обчислює a / b.
     * @throws ArithmeticException якщо дільник дорівнює нулю
     */
    double divide(double a, double b);
}
