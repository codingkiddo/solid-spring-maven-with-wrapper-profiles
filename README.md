# SOLID Spring Boot (Maven)

- **Dev (H2, default):**
  ```bash
  ./mvnw spring-boot:run
  ```

- **Prod profile (Postgres):**
  ```bash
  ./mvnw -Pprod spring-boot:run
  # or
  SPRING_PROFILES_ACTIVE=prod ./mvnw spring-boot:run
  ```

- **Swagger UI:** http://localhost:8080/swagger-ui.html  
- **API Docs:** http://localhost:8080/v3/api-docs

## Docker
```
docker compose up --build
```

## Build & Test
```
./mvnw clean verify
```
