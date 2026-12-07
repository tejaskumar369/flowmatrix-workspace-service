# FlowMatrix Workspace Service

The Workspace Service is a microservice within the FlowMatrix platform. It manages workspaces belonging to organizations and provides REST APIs for creating, retrieving, updating, and deleting workspaces.

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- MySQL 8
- Maven
- Lombok
- Spring Boot Actuator
- Springdoc OpenAPI / Swagger UI

## Features

- Create a new workspace
- Retrieve all workspaces
- Retrieve a workspace by ID
- Retrieve workspaces by organization ID
- Update workspace details
- Delete a workspace
- Automatic creation and update timestamps
- Request validation
- Global exception handling
- Swagger API documentation
- MySQL database integration

## Project Structure

```text
workspace-service/
├── src/
│   ├── main/
│   │   ├── java/com/flowmatrix/workspace/
│   │   │   ├── controller/
│   │   │   │   └── WorkspaceController.java
│   │   │   ├── dto/
│   │   │   │   ├── CreateWorkspaceRequest.java
│   │   │   │   └── WorkspaceResponse.java
│   │   │   ├── entity/
│   │   │   │   └── Workspace.java
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── repository/
│   │   │   │   └── WorkspaceRepository.java
│   │   │   ├── service/
│   │   │   │   └── WorkspaceService.java
│   │   │   └── WorkspaceServiceApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-example.properties
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Database Configuration

Database: `flowmatrix_workspace`

Database: MySQL

Default application port: `8089`

Configure your database credentials in:

`src/main/resources/application.properties`

Use `application-example.properties` as a configuration template.

**Important:** Never commit actual database passwords, JWT secrets, or other sensitive credentials to GitHub.

## Running the Application

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/flowmatrix-workspace-service.git
```

### 2. Navigate to the project

```bash
cd flowmatrix-workspace-service
```

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE flowmatrix_workspace;
```

Configure your MySQL username and password in `application.properties`.

### 4. Run the application

Using Maven Wrapper:

```bash
.\mvnw.cmd spring-boot:run
```

The service starts at:

`http://localhost:8089`

## API Endpoints

Base URL:

`http://localhost:8089/api/v1/workspaces`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/workspaces` | Create workspace |
| GET | `/api/v1/workspaces` | Retrieve all workspaces |
| GET | `/api/v1/workspaces/{id}` | Retrieve workspace by ID |
| GET | `/api/v1/workspaces/organization/{organizationId}` | Retrieve workspaces by organization |
| PUT | `/api/v1/workspaces/{id}` | Update workspace |
| DELETE | `/api/v1/workspaces/{id}` | Delete workspace |

## Sample Request

### Create Workspace

**POST** `/api/v1/workspaces`

```json
{
  "name": "FlowMatrix Development",
  "code": "FLOW-WS-001",
  "description": "Main development workspace",
  "organizationId": 1,
  "ownerId": 5
}
```

## API Documentation

Swagger UI:

`http://localhost:8089/swagger-ui/index.html`

OpenAPI JSON:

`http://localhost:8089/v3/api-docs`

## Health Check

Spring Boot Actuator health endpoint:

`http://localhost:8089/actuator/health`

## Integration

The Workspace Service is designed to work with other FlowMatrix microservices, particularly:

- Organization Service
- Identity Service
- Project Service
- API Gateway

It maintains organization and owner reference IDs to associate workspaces with their respective organizations and users.

Cross-service reference validation and tenant-level authorization are planned for further integration.

## Development Status

**Status: Initial CRUD implementation completed and tested.**

- Workspace creation: Completed
- Workspace retrieval: Completed
- Workspace update: Completed
- Workspace deletion: Completed
- MySQL integration: Completed
- Swagger documentation: Completed
- Actuator health check: Verified

## License

This project is developed as part of the FlowMatrix platform.