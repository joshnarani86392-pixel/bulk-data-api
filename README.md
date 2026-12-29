# Bulk Data API
REST API for bulk create, read, update and delete of products.

## Tech
Java 21, Spring Boot 4.1, Hibernate, PostgreSQL 17, JUnit 5, Mockito, Swagger, Docker

## Run with Docker
    docker compose up --build
Swagger UI: http://localhost:8081/swagger-ui.html

## Run tests (needs JDK 21 or newer and Maven)
    mvn test

## Endpoints
- POST /api/products/bulk
- GET /api/products?page=0&size=100
- PUT /api/products/bulk
- DELETE /api/products/bulk

## Design decisions
- Sequence IDs and JDBC batching for faster bulk writes
- Transactions: a bulk request fully succeeds or fully fails
- Maximum 1000 records per request; the list is paginated

## Screenshots
![Bulk insert](screenshots/post.png)
![Fetch](screenshots/Get.png)
![Tests](screenshots/Tests.png)
