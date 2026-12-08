package ua.khai.calc.app;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * Форматує результат для користувача: прибирає похибку подання double
 * (0.49999999999999994 → 0.5) і зайві нулі (5.0 → 5).
 */
public final class ResultFormatter {

    private static final MathContext PRECISION = new MathContext(12);

    private ResultFormatter() {
    }

    public static String format(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return Double.toString(value);
        }
        BigDecimal d = new BigDecimal(value).round(PRECISION).stripTrailingZeros();
        if (d.signum() == 0) {
            return "0";
        }
        return d.abs().compareTo(new BigDecimal("1e15")) >= 0 ? d.toString() : d.toPlainString();
    }
}
