# SpyDiet — Backend

Backend for a diet-tracking app: users set macro/calorie targets in a diet plan, log food intake
against a food database, and track progress toward those targets.

## Stack

Java 25, Spring Boot 3, Spring Data JPA, PostgreSQL 16, Lombok, Maven.

## Implementation notes

- Data model: `User`, `DietPlan` (macro/calorie targets, owned by a user), `MealTemplate`
  (reusable meal definitions), `Food` (nutrition per 100g), `FoodLog` (a logged intake entry).
- Currently only the model and repository layers exist — there is no service or controller layer
  yet, so **there is no REST API to call**. `TestDataRunner` is a `CommandLineRunner` that seeds a
  test user/foods/diet plan and exercises the repositories on every application start, printing
  results to the console; it's a manual smoke test, not part of the intended runtime behavior.

## How to run

```bash
# configure src/main/resources/application.properties with your PostgreSQL connection
mvn spring-boot:run
```

On start it seeds test data and prints repository query results to the console (see
`TestDataRunner`). There is no HTTP endpoint to hit yet.

## Limitations

- No REST controllers or service layer — the "backend" is a data model and repositories so far,
  not a callable API.
- No authentication.
- `TestDataRunner` writes to the database on every boot; it should be removed or gated behind a
  profile before this becomes a real service.

<!-- TODO GABRIEL: is the controller/service layer in progress, or is this on hold? Worth updating
this README once there's an actual API surface. -->
