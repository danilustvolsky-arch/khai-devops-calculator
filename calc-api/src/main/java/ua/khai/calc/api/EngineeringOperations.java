package ua.khai.calc.api;

/**
 * Операції інженерного калькулятора.
 */
public interface EngineeringOperations {
    /** Піднесення до степеня: base^exponent. */
    double power(double base, double exponent);

    /** Квадратний корінь. @throws ArithmeticException для від'ємного аргументу */
    double sqrt(double value);

    /** Натуральний логарифм. @throws ArithmeticException для аргументу <= 0 */
    double ln(double value);

    /** Синус кута в градусах. */
    double sinDeg(double degrees);

    /** Косинус кута в градусах. */
    double cosDeg(double degrees);

    /** Факторіал невід'ємного цілого n (n <= 20). */
    long factorial(int n);
}
