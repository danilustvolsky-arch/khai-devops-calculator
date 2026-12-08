# Калькулятор (звичайний / інженерний)

Навчальний проєкт для Завдання №1 з дисципліни «DevOps та Continuous Monitoring» (ХАІ, гр. 156н).

## Структура (solution)
| Модуль | Призначення | Роль |
|---|---|---|
| `calc-api` | Інтерфейси операцій: `Addition`, `Subtraction`, `Multiplication`, `Division`, `EngineeringOperations` | тімлід |
| `calc-core` | Реалізації `BasicCalculator`, `ScientificCalculator` | розробник |
| `calc-app` | Консольний інтерфейс | розробник |
| тести | JUnit 5 у `calc-core`, `calc-app` | тестувальник |

## Гілки
- `main` — стабільна версія;
- `dev/*` — розроблення функціональності;
- `test/*` — тести й виправлення дефектів.

## Збірка і запуск
```sh
mvn -B package
java -jar calc-app/target/calc-app-1.0.0.jar          # інтерактивний режим
java -jar calc-app/target/calc-app-1.0.0.jar 2 ^ 10   # один вираз
```
Підтримувані вирази: `a + b`, `a - b`, `a * b`, `a / b`, `a ^ b`, `sqrt x`, `ln x`, `sin x`, `cos x` (градуси), `fact n`.

## Тести
```sh
mvn -B verify      # компіляція + unit-тести JUnit 5
```
Звіти тестів: `*/target/surefire-reports/`.
Запуск окремого тесту: `mvn -B test -pl calc-core -Dtest=BasicCalculatorTest`.

## Ролі в проєкті
Студент виконує роботу самостійно (єдиний студент групи 156н), тому всі ролі — тімлід, розробник, тестувальник — виконує одна особа. Розподіл робіт відображено гілками та Pull Request-ами.

## Безперервна інтеграція (Jenkins)

`Jenkinsfile` описує конвеєр: **Lint (Checkstyle)** → **Build** → **Unit tests** (звіт JUnit) → **Package** (jar в артефактах збірки). Правила лінтера — `config/checkstyle/checkstyle.xml`; локально: `mvn validate` (Checkstyle виконується на фазі validate, порушення зупиняють збірку). Збірка запускається webhook-ом GitHub на кожен push.

## Організація

Сховище належить організації GitHub [khai-156n-ustvolskyi](https://github.com/khai-156n-ustvolskyi); доступ надано команді `calculator-team` (роль Maintain).
