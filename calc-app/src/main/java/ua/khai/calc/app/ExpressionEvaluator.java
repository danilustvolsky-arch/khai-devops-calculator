package ua.khai.calc.app;

import java.util.Locale;
import java.util.Map;
import ua.khai.calc.api.EngineeringCalculator;

/**
 * Розбирає рядок виду "2 + 3" або "sqrt 16" і викликає відповідну операцію.
 */
public class ExpressionEvaluator {

    private final EngineeringCalculator calc;

    public ExpressionEvaluator(EngineeringCalculator calc) {
        this.calc = calc;
    }

    /**
     * Обчислює вираз.
     *
     * @param line бінарний вираз "a op b" (op: + - * / ^ %, де "a % b" — b відсотків від a) або функція "f x"
     *             (f: sqrt, ln, sin, cos, fact)
     * @return результат
     * @throws IllegalArgumentException якщо вираз не розпізнано
     */
    public double evaluate(String line) {
        String[] t = line.trim().split("\s+");
        if (t.length == 3) {
            double a = parse(t[0]);
            double b = parse(t[2]);
            return switch (t[1]) {
                case "+" -> calc.add(a, b);
                case "-" -> calc.subtract(a, b);
                case "*" -> calc.multiply(a, b);
                case "/" -> calc.divide(a, b);
                case "^" -> calc.power(a, b);
                case "%" -> calc.divide(calc.multiply(a, b), 100);
                default -> throw new IllegalArgumentException("Невідома операція: " + t[1]);
            };
        }
        if (t.length == 2) {
            double x = parse(t[1]);
            return switch (t[0].toLowerCase(Locale.ROOT)) {
                case "sqrt" -> calc.sqrt(x);
                case "ln" -> calc.ln(x);
                case "sin" -> calc.sinDeg(x);
                case "cos" -> calc.cosDeg(x);
                case "fact" -> calc.factorial((int) x);
                default -> throw new IllegalArgumentException("Невідома функція: " + t[0]);
            };
        }
        throw new IllegalArgumentException("Формат: \"a op b\" або \"функція x\"");
    }

    private static double parse(String s) {
        try {
            return Double.parseDouble(s.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Не число: " + s, e);
        }
    }
}
