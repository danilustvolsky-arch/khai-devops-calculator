package ua.khai.calc.api;

/**
 * Додавання. Інтерфейс проєктує тімлід, реалізує розробник.
 */
@FunctionalInterface
public interface Addition {
    /**
     * Обчислює a + b.
     */
    double add(double a, double b);
}
