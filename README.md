# Demographics Backend

Spring Boot application that periodically fetches demographic data
from ArcGIS REST API, aggregates population by state, and exposes
results via REST API.

## Tech stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database

## How to run
1. Set Java 17
2. mvn spring-boot:run
3. POST /api/admin/refresh
4. GET /api/stats
