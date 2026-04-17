# Smart Expense & Budgeting Platform

## Overview
A production-ready microservices platform for expense tracking, budgeting, and analytics, built with Java 11+, Spring Boot, Spring Cloud, JWT Security, OpenFeign, H2, MapStruct, Lombok, and Docker Compose.

## Architecture
- **Eureka Server**: Service registry
- **API Gateway**: Central entry point, JWT validation
- **Auth Service**: User authentication, JWT issuing
- **User Service**: User management
- **Expense Service**: Expense CRUD
- **Budget Service**: Budget CRUD
- **Analytics Service**: Analytics/reporting

Each service has:
- Clean architecture (controller, service, repository, dto, entity, mapper, config, exception)
- H2 in-memory DB with sample data
- OpenAPI/Swagger docs
- Dockerfile

## Prerequisites
- Java 11+ (JDK 11 or 17 recommended)
- Maven 3.6+
- Docker & Docker Compose

## How to Build
1. **Clone the repo**
2. **Build all services**
   ```sh
   cd smartexpensebudgetingplatform
   mvn clean package -DskipTests
   ```
   (Repeat for each service if building individually)

## How to Run (Docker Compose)
1. **Build Docker images and start all services:**
   ```sh
   docker-compose up --build
   ```
2. **Access services:**
   - Eureka Dashboard: http://localhost:8761
   - API Gateway: http://localhost:8080
   - Auth Service: http://localhost:9001
   - User Service: http://localhost:9002
   - Expense Service: http://localhost:9003
   - Budget Service: http://localhost:9004
   - Analytics Service: http://localhost:9005
   - Swagger UI: `/swagger-ui.html` on each service (e.g., http://localhost:9001/swagger-ui.html)
   - H2 Console: `/h2-console` on each service (e.g., http://localhost:9001/h2-console)

## How to Test
- **Unit tests:**
  ```sh
  mvn test
  ```
  (Run in each service directory)
- **API testing:**
  - Use Swagger UI for each service to try endpoints
  - Use Postman or curl for manual API calls
- **Authentication:**
  - Register/login via `/auth/register` and `/auth/login` (Auth Service)
  - Use returned JWT as `Authorization: Bearer <token>` for protected endpoints
- **Sample Data:**
  - Each service loads sample data from `data.sql` (if present)

## Project Structure
```
smartexpensebudgetingplatform/
├── eureka-server/
├── api-gateway/
├── auth-service/
├── user-service/
├── expense-service/
├── budget-service/
├── analytics-service/
├── docker-compose.yml
└── README.md
```

## Key Technologies
- Spring Boot, Spring Cloud (Eureka, Gateway, OpenFeign)
- Spring Security (JWT, BCrypt)
- H2 Database
- Lombok, MapStruct
- JUnit, Mockito
- Swagger/OpenAPI
- Docker, Docker Compose

## Notes
- All endpoints except `/auth/**` are secured via JWT.
- Each service is independently deployable and uses its own H2 DB.
- For local development, you can run services individually via `mvn spring-boot:run`.

---

For any issues or contributions, please open an issue or PR.
