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

## Збірка і тести
```sh
mvn -B verify      # компіляція + unit-тести JUnit 5
```
Звіти тестів: `*/target/surefire-reports/`.

## Ролі в проєкті
Студент виконує роботу самостійно (єдиний студент групи 156н), тому всі ролі — тімлід, розробник, тестувальник — виконує одна особа. Розподіл робіт відображено гілками та Pull Request-ами.

Запуск окремого тесту: `mvn -B test -pl calc-core -Dtest=BasicCalculatorTest`.
