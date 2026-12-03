# StudioFlow API

StudioFlow is a REST API foundation for managing interior design studio clients and projects. It uses a layered Spring Boot architecture: controllers handle HTTP, services enforce business rules, repositories access MySQL, and DTOs keep persistence entities out of API responses.

## Project owner and developer

**Rajesh Tekumalla**

GitHub: [@rajeshtekumalla](https://github.com/rajeshtekumalla)

## Technology

- Java 21
- Spring Boot 3.5.16
- Spring Web, Spring Data JPA, Bean Validation
- MySQL 8 and Flyway migrations
- JUnit 5, Mockito, MockMvc, and H2 for isolated integration tests

## Requirements

- JDK 21
- MySQL 8

The Maven wrapper downloads Maven 3.9.11 when first run. It does not require a separate Maven installation.

## Configure the database

Create an empty database and a least-privilege application user in MySQL:

```sql
CREATE DATABASE studioflow;
CREATE USER 'studioflow'@'localhost' IDENTIFIED BY 'replace-with-a-local-password';
GRANT ALL PRIVILEGES ON studioflow.* TO 'studioflow'@'localhost';
```

Set environment variables before starting the application:

```powershell
$env:DB_URL = 'jdbc:mysql://localhost:3306/studioflow?serverTimezone=UTC'
$env:DB_USERNAME = 'studioflow'
$env:DB_PASSWORD = 'replace-with-a-local-password'
```

Flyway applies versioned migrations at startup. Hibernate validates the schema and does not generate or update tables. Do not edit a migration after it has been applied; add a new migration instead.

## Build, test, and run

```powershell
./mvnw.cmd clean verify
./mvnw.cmd spring-boot:run
```

The application listens at `http://localhost:8080`. Open that address in a browser for the StudioFlow workspace, where you can add, view, and delete clients and projects. Delete actions ask for confirmation; a client with linked projects must have those projects deleted first. The REST API remains available for tools and other applications. Tests use an in-memory H2 database in MySQL compatibility mode and do not connect to application MySQL data.

## API overview

### Clients

- `POST /api/clients`
- `GET /api/clients`
- `GET /api/clients/{id}`
- `PUT /api/clients/{id}`
- `DELETE /api/clients/{id}`
- `GET /api/clients/search?name=Rajesh`

Create/update body:

```json
{
  "fullName": "Rajesh Tekumalla",
  "email": "rajesh@example.com",
  "phoneNumber": "+1-555-0100",
  "address": "Optional address"
}
```

### Projects

- `POST /api/projects`
- `GET /api/projects?page=0&size=10&sortBy=createdAt&direction=desc`
- `GET /api/projects/{id}`
- `PUT /api/projects/{id}`
- `DELETE /api/projects/{id}`
- `GET /api/projects/client/{clientId}`
- `GET /api/projects/status/{status}`
- `GET /api/projects/type/{type}`
- `GET /api/projects/search?name=Apartment`

Project create/update body:

```json
{
  "projectName": "Apartment Refresh",
  "description": "Living room and kitchen redesign",
  "clientId": 1,
  "projectType": "RESIDENTIAL",
  "projectStatus": "PLANNING",
  "estimatedBudget": 25000.00,
  "startDate": "2026-12-01",
  "expectedEndDate": "2027-03-01"
}
```

Allowed project types: `RESIDENTIAL`, `COMMERCIAL`, `OFFICE`, `RENOVATION`. Allowed statuses: `PLANNING`, `DESIGN`, `IN_PROGRESS`, `ON_HOLD`, `COMPLETED`, `CANCELLED`. Project list, status, type, and search endpoints accept page/sort parameters. Page size is limited to 100. Supported sort fields are `createdAt`, `projectName`, `startDate`, `expectedEndDate`, and `estimatedBudget`.

Successful creates return `201 Created`, deletes return `204 No Content`, validation errors return `400`, missing records return `404`, and duplicate/conflicting data returns `409`. Error responses include a timestamp, HTTP status, message, and field errors when available.

### Tasks and project progress

- `POST /api/projects/{projectId}/tasks`
- `GET /api/projects/{projectId}/tasks`
- `PUT /api/projects/{projectId}/tasks/{taskId}`
- `DELETE /api/projects/{projectId}/tasks/{taskId}`
- `GET /api/projects/{projectId}/progress`

Task statuses are `TODO`, `IN_PROGRESS`, `COMPLETED`, and `CANCELLED`. Progress is the percentage of project tasks in `COMPLETED` status; a project with no tasks reports 0%.

Example task body:

```json
{
  "title": "Choose materials",
  "description": "Review flooring and paint samples",
  "status": "TODO",
  "dueDate": "2027-01-15"
}
```

### Payments, expenses, and financial summary

- `POST /api/projects/{projectId}/payments`
- `GET /api/projects/{projectId}/payments`
- `POST /api/projects/{projectId}/expenses`
- `GET /api/projects/{projectId}/expenses`
- `GET /api/projects/{projectId}/financials`

Projects need an estimated budget before recording payments or expenses. Amounts must be positive, and the cumulative payments or expenses for a project cannot exceed its estimated budget. The financial summary reports total payments, outstanding payments (budget minus payments), total expenses, and budget remaining after expenses.

Example payment body:

```json
{
  "amount": 5000.00,
  "paidAt": "2026-12-03",
  "note": "Initial deposit"
}
```

Example expense body:

```json
{
  "amount": 850.00,
  "category": "Lighting",
  "spentAt": "2026-12-03",
  "note": "Pendant fixtures"
}
```

### Client feedback

- `POST /api/projects/{projectId}/feedback`
- `GET /api/projects/{projectId}/feedback`

Ratings must be from 1 to 5.

```json
{
  "rating": 5,
  "comment": "The finished space looks wonderful."
}
```
