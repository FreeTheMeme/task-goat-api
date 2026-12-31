# TaskGoat API Documentation

TaskGoat is a task management backend API built with Spring Boot and MySQL, featuring gamification via **grass blades** and support for recurring tasks.

## Tech Stack

- **Java**: 25
- **Framework**: Spring Boot 4.2.1 (Web, Data JPA, Validation)
- **Database**: MySQL 8.0
- **Build Tool**: Maven (`./mvnw`)
- **Containers**: Docker & Docker Compose, Adminer

## Getting Started

### Option 1: Docker Compose (Recommended)

Start the API, MySQL database, and Adminer together:

```sh
cp .env.example .env
# Set DB_PASSWORD and DB_ROOT_PASSWORD in .env before deployment.
docker compose up --build -d
```

Services exposed:
- **TaskGoat API**: `http://localhost:80` (mapped to container port `8080`)
- **MySQL**: `localhost:3306`
- **Adminer (DB UI)**: `http://localhost:8081`

To stop the stack:

```sh
docker compose down
```

To stop the stack and wipe the database volume:

```sh
docker compose down -v
```

### Option 2: Run Locally with Maven

Ensure a MySQL 8.0 instance is running and has a `TaskGoat` database accessible to the configured user, then run:

```sh
./mvnw spring-boot:run
```

To run tests:

```sh
./mvnw test
```

## Configuration

Docker Compose reads these variables from `.env` (copy [.env.example](.env.example) to get started). The application reads `PORT`, `DB_URL`, `DB_USER`, and `DB_PASSWORD`; `DB_URL` is built by Compose from the database service name and `DB_NAME`.

| Variable | Default (Local) | Docker Compose Value | Description |
| --- | --- | --- | --- |
| `APP_PORT` | N/A | `80` | Host port exposed for the API |
| `PORT` | `8080` | `8080` | Application port inside the container |
| `DB_NAME` | `TaskGoat` | `TaskGoat` | MySQL database name |
| `DB_URL` | `jdbc:mysql://localhost:3306/TaskGoat?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC` | Built from `DB_NAME` | JDBC connection URL |
| `DB_USER` | `user` | `user` | MySQL application username |
| `DB_PASSWORD` | `user` | `change-me` | MySQL application password; replace before deployment |
| `DB_ROOT_PASSWORD` | N/A | `change-me` | MySQL root password; replace before deployment |

For local Maven runs, Spring Boot uses the localhost JDBC URL and credentials shown in [application.properties](src/main/resources/application.properties) unless you set `DB_URL`, `DB_USER`, or `DB_PASSWORD` in the process environment.

## API Endpoints

Base URL: `http://localhost` (Docker) or `http://localhost:8080` (local Maven)

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/tasks` | List all tasks ordered by `id` |
| `GET` | `/tasks/{id}` | Get a single task by `id` |
| `POST` | `/tasks` | Create a new task (forces `id` to `0`) |
| `PUT` | `/tasks` | Update an existing task |
| `DELETE` | `/tasks/{id}` | Delete a task by `id` |

### Example Request (`POST /tasks`)

```json
{
  "name": "Water the plants",
  "description": "Use the watering can on the balcony",
  "grassBlades": 10,
  "isDone": false,
  "recurrenceType": "WEEKLY",
  "nextOccurrence": "2026-01-07T09:00:00",
  "recurrencePattern": null,
  "dueDate": "2026-01-01T18:00:00"
}
```

### `Task` Fields

| Field | Type | Description |
| --- | --- | --- |
| `id` | `int` | Auto-generated primary key |
| `name` | `string` | Task name (required) |
| `description` | `string` | Task description (max 255 chars) |
| `grassBlades` | `int` | Gamification value for the task |
| `isDone` | `boolean` | Completion status |
| `recurrenceType` | `enum` | `DAILY`, `WEEKLY`, `MONTHLY`, `YEARLY`, `CUSTOM` |
| `nextOccurrence` | `LocalDateTime` | Next scheduled occurrence |
| `recurrencePattern` | `string` | Custom recurrence pattern |
| `dueDate` | `LocalDateTime` | Task due date |
| `createdAt` | `LocalDateTime` | Creation timestamp |
| `updatedAt` | `LocalDateTime` | Last update timestamp |

## Project Structure

```text
.
├── docker-compose.yml
├── dockerfile
├── pom.xml
└── src/main/
    ├── java/net/tinlab/task_goat/
    │   ├── TaskGoatApplication.java
    │   ├── controller/TaskController.java
    │   ├── dao/TaskDao.java
    │   ├── entity/
    │   │   ├── RecurrenceType.java
    │   │   ├── Task.java
    │   │   └── TaskStatus.java
    │   └── service/TaskService.java
    └── resources/application.properties
```
