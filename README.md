# University Management System

A polished Spring Boot 3 REST API for managing students, student profiles, courses, and lessons. The project is designed to be midterm-ready: clean architecture, strong JPA mapping, DTO-driven APIs, validation, exception handling, Swagger UI, H2 demo support, and sample seed data are all included.

## Highlights

- Java 17+ and Spring Boot 3
- Clean layered architecture
- DTO-based API design
- One-to-One, Many-to-Many, and One-to-Many JPA mappings
- Proper bidirectional relationship handling
- Cascade and orphan removal configured safely
- Global exception handling with consistent API responses
- Swagger / OpenAPI documentation
- H2 console for quick demonstration
- Optional PostgreSQL profile
- Docker Compose for full-stack demo startup

## Tech Stack

- Java 17+
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- Hibernate
- Lombok
- Validation API
- Jackson
- H2 Database
- PostgreSQL driver
- Springdoc OpenAPI
- Maven

## Architecture

```text
src/main/java/com/university/managementsystem
├── config
├── controller
├── dto
│   ├── common
│   ├── request
│   └── response
├── entity
├── exception
├── mapper
├── repository
└── service
    └── impl
```

## Domain Model

1. `Student` <-> `StudentProfile` = One-to-One
2. `Student` <-> `Course` = Many-to-Many
3. `Course` -> `Lesson` = One-to-Many

## Running the Project

### Default demo mode with H2

```bash
mvn spring-boot:run
```

Application URLs:

- API base: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api-docs`
- H2 Console: `http://localhost:8080/h2-console`

H2 connection values:

- JDBC URL: `jdbc:h2:mem:umsdb`
- Username: `sa`
- Password: empty

### PostgreSQL mode

Create a PostgreSQL database, then run:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

Optional environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

Default PostgreSQL fallback values are defined in `application-postgres.properties`.

### Docker Compose

To start PostgreSQL, Adminer, and the Spring Boot app together:

```bash
docker compose up --build
```

Service URLs:

- App API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Adminer: `http://localhost:8081`
- PostgreSQL: `localhost:5432`

Adminer login values:

- System: `PostgreSQL`
- Server: `postgres`
- Username: `postgres`
- Password: `postgres`
- Database: `university_management`

To stop the stack:

```bash
docker compose down
```

To stop and remove the PostgreSQL volume too:

```bash
docker compose down -v
```

## Seed Data

On startup the app inserts:

- 2 students
- 2 courses
- 4 lessons
- course enrollments between the seeded students and courses

This makes the demo ready immediately after startup.

## API Response Format

All endpoints return a consistent wrapper:

```json
{
  "success": true,
  "status": 200,
  "message": "Student retrieved successfully",
  "timestamp": "2026-03-13T12:00:00",
  "data": {}
}
```

## Endpoints

### Students

- `POST /students`
- `POST /students/{studentId}/courses/{courseId}`
- `GET /students/{id}`
- `DELETE /students/{id}`

### Courses

- `POST /courses`
- `POST /courses/{courseId}/lessons`
- `GET /courses/{id}`

## Example Requests

### Create student

`POST /students`

```json
{
  "firstName": "Aruzhan",
  "lastName": "Bekova",
  "email": "aruzhan.bekova@example.com",
  "profile": {
    "address": "78 Central Campus Road, Astana",
    "phone": "+7-777-555-7788",
    "birthDate": "2004-02-11"
  }
}
```

### Create course with lessons

`POST /courses`

```json
{
  "title": "Software Engineering",
  "credits": 6,
  "lessons": [
    {
      "topic": "Requirements Engineering",
      "duration": 90
    },
    {
      "topic": "System Design Fundamentals",
      "duration": 110
    }
  ]
}
```

### Add lesson to course

`POST /courses/1/lessons`

```json
{
  "topic": "REST API Design",
  "duration": 95
}
```

### Assign student to course

`POST /students/1/courses/2`

Request body: none

## Example Responses

### Get student

`GET /students/1`

```json
{
  "success": true,
  "status": 200,
  "message": "Student retrieved successfully",
  "timestamp": "2026-03-13T12:00:00",
  "data": {
    "id": 1,
    "firstName": "Amina",
    "lastName": "Suleimen",
    "fullName": "Amina Suleimen",
    "email": "amina.suleimen@example.com",
    "enrolledCoursesCount": 2,
    "profile": {
      "id": 1,
      "address": "12 Student Avenue, Qyzylorda",
      "phone": "+7-701-555-1001",
      "birthDate": "2003-04-18"
    },
    "courses": [
      {
        "id": 1,
        "title": "Advanced Java Programming",
        "credits": 5,
        "lessonCount": 2
      },
      {
        "id": 2,
        "title": "Database Systems",
        "credits": 4,
        "lessonCount": 2
      }
    ]
  }
}
```

### Get course

`GET /courses/2`

```json
{
  "success": true,
  "status": 200,
  "message": "Course retrieved successfully",
  "timestamp": "2026-03-13T12:00:00",
  "data": {
    "id": 2,
    "title": "Database Systems",
    "credits": 4,
    "enrolledStudentsCount": 2,
    "lessonCount": 2,
    "students": [
      {
        "id": 1,
        "fullName": "Amina Suleimen",
        "email": "amina.suleimen@example.com"
      },
      {
        "id": 2,
        "fullName": "Daniel Walker",
        "email": "daniel.walker@example.com"
      }
    ],
    "lessons": [
      {
        "id": 3,
        "topic": "Relational Modeling",
        "duration": 80
      },
      {
        "id": 4,
        "topic": "Normalization Workshop",
        "duration": 70
      }
    ]
  }
}
```

## Relationship Behavior

- Saving a student also saves the linked student profile.
- Assigning a student to a course updates both sides of the many-to-many relationship.
- Saving a course with lessons persists the lessons automatically.
- Deleting a student removes the profile and join table rows, but keeps courses intact.
- DTO mapping prevents infinite JSON recursion and keeps the API clean.

## Validation and Error Handling

The project validates input with annotations like:

- `@NotBlank`
- `@Email`
- `@NotNull`
- `@Positive`
- `@Past`
- `@Size`

Custom exceptions included:

- `ResourceNotFoundException`
- `BusinessLogicException`

Global validation and runtime errors are handled by `@RestControllerAdvice`.

## Build Verification

Verified locally with:

```bash
mvn test
```

## Suggested Demo Flow

1. Open Swagger UI and show the endpoint documentation.
2. Show seeded data through `GET /students/1` and `GET /courses/2`.
3. Create a new student with nested profile data.
4. Create a new course with nested lessons to demonstrate cascading.
5. Assign the student to a course and show the updated response.
6. Open the H2 console and briefly show the generated relational tables.

## Key Files

- `pom.xml`
- `src/main/resources/application.properties`
- `src/main/resources/application-postgres.properties`
- `src/main/java/com/university/managementsystem/entity`
- `src/main/java/com/university/managementsystem/controller`
- `src/main/java/com/university/managementsystem/service/impl`
- `src/main/java/com/university/managementsystem/exception/GlobalExceptionHandler.java`
- `TESTING_GUIDE_RU.md`
