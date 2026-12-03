# User Management

Spring Boot REST API to create, view, update and delete user records.

## Requirements
- Java 17+
- Maven 3.6+
- VS Code (Extension Pack for Java recommended)

## Run
Open this folder in VS Code, open Terminal and run:

```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8080/api/users`

## User fields
- `userId` — generated automatically
- `name`
- `email` — must be valid and unique
- `role`

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/users` | Create user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{userId}` | Get user by ID |
| PUT | `/api/users/{userId}` | Update user |
| DELETE | `/api/users/{userId}` | Delete user |

### POST example
Send to `POST http://localhost:8080/api/users`:

```json
{
  "name": "Sanjana",
  "email": "sanjana@example.com",
  "role": "USER"
}
```

Do not include `userId` when creating a user; it is generated automatically.

## H2 Console
Open `http://localhost:8080/h2-console` while the application is running.

- JDBC URL: `jdbc:h2:mem:userdb`
- Username: `sa`
- Password: leave blank

This is an in-memory database. Its data is cleared when the application stops.

## Project structure

```text
User-Management/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/user/management/
    │   │   ├── UserManagementApplication.java
    │   │   ├── controller/UserController.java
    │   │   ├── service/UserService.java
    │   │   ├── repository/UserRepository.java
    │   │   ├── model/User.java
    │   │   └── exception/
    │   └── resources/application.properties
    └── test/java/com/user/management/
```
