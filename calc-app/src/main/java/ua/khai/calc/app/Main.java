package ua.khai.calc.app;

import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import ua.khai.calc.core.ScientificCalculator;

/**
 * Консольний інтерфейс калькулятора.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) throws IOException {
        // Вивід завжди в UTF-8: без цього кирилиця псується, коли stdout перенаправлено
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        ExpressionEvaluator evaluator = new ExpressionEvaluator(new ScientificCalculator());
        if (args.length > 0) {
            System.out.println(ResultFormatter.format(evaluator.evaluate(String.join(" ", args))));
            return;
        }
        System.out.println("Калькулятор. Приклади: 2 + 3, 10 / 4, 2 ^ 8, sqrt 16, sin 30, fact 5. Вихід: q");
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        String line;
        while (true) {
            System.out.print("> ");
            line = in.readLine();
            if (line == null || line.trim().equalsIgnoreCase("q")) {
                break;
            }
            if (line.isBlank()) {
                continue;
            }
            try {
                System.out.println("= " + ResultFormatter.format(evaluator.evaluate(line)));
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }
}
