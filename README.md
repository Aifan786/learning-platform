# Learning Platform - Course & Cohort Management API

REST API built with Java 17, Spring Boot 3, Spring Data JPA and MySQL.
It manages courses, cohorts and learner enrolments.

## Project structure

```
src/main/java/com/learningplatform
├── controller    -> REST controllers
├── service       -> business logic
├── repository    -> JPA repositories
├── entity        -> JPA entities and enums
├── dto           -> request / response objects
├── exception     -> custom exceptions and GlobalExceptionHandler
└── config        -> Swagger config
```

## How to run

1. Install Java 17+, Maven and MySQL.
2. Set your MySQL username and password in `src/main/resources/application.properties`.
   The database `learning_platform` is created automatically.
3. Start the application:
   ```
   mvn spring-boot:run
   ```
4. API documentation (Swagger UI): http://localhost:8080/swagger-ui.html  And API docs: http://localhost:8080/v3/api-docs

![img.png](img.png)

![img_2.png](img_2.png)