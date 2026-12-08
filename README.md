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

## Збірка
```sh
mvn -B verify
java -jar calc-app/target/calc-app-1.0.0.jar "2 + 3"
```
