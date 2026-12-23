# Project Tracker API

A RESTful backend application built using Java and Spring Boot to manage projects. It provides CRUD operations, project searching, status filtering, pagination, and sorting with PostgreSQL database integration.

## Features

- Create, retrieve, update, and delete projects.
- Search projects by name using partial, case-insensitive matching.
- Filter projects by status.
- Search projects by name and status together.
- Pagination and sorting.
- Input validation and global exception handling.
- Swagger/OpenAPI API documentation.
- Unit testing using JUnit and Mockito.
- Docker and Docker Compose support.
- Automated build and test execution using GitHub Actions.

## Technology Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- JUnit 5 and Mockito
- Swagger / OpenAPI
- Docker and Docker Compose
- Git and GitHub Actions

## Project Structure

```text
src/main/java/com/example/projecttracker
    controller/
    dto/
    entity/
    exception/
    repository/
    service/

src/main/resources/
    application.properties

src/test/java/
    service/

.github/workflows/
    ci.yml
```

## API Endpoints

Base URL: `/api/projects`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/projects` | Create a project |
| GET | `/api/projects` | Retrieve all projects |
| GET | `/api/projects/{id}` | Retrieve a project by ID |
| PUT | `/api/projects/{id}` | Update a project |
| DELETE | `/api/projects/{id}` | Delete a project |
| GET | `/api/projects/filter?status=PLANNED` | Filter projects by status |
| GET | `/api/projects/search?name=Tracker` | Search by project name |
| GET | `/api/projects/search/by-name-and-status?name=Tracker&status=PLANNED` | Search by name and status |

Pagination and sorting are supported on list, filter, and search endpoints.

## Running with Docker

### Prerequisites

- Docker Desktop
- Git

### Setup

Clone the repository:

```bash
git clone https://github.com/kishorevb04-max/project-tracker-api.git
cd project-tracker-api
```

Create a `.env` file in the project root:

```properties
POSTGRES_PASSWORD=your_local_password
```

Build the application:

```powershell
.\mvnw.cmd clean package
```

Start the application and PostgreSQL:

```bash
docker compose up --build -d
```

Check running containers:

```bash
docker compose ps
```

## API Documentation

Once the application starts, access Swagger UI:

http://localhost:8080/swagger-ui/index.html

Use Swagger UI to explore and test the REST API endpoints.

## Running Tests

Execute the automated tests using Maven:

```powershell
.\mvnw.cmd clean verify
```

## Continuous Integration

GitHub Actions automatically builds the application and runs tests whenever code is pushed or a pull request is created.

The workflow configuration is available at:

`.github/workflows/ci.yml`

## Database

- Database: PostgreSQL
- Database name: `project_tracker_db`
- Docker Compose manages the PostgreSQL container and persistent volume.
- Database credentials are provided through environment variables.

Do not commit your local `.env` file.

## Author

Kishore