# Course Management REST API

A lightweight, in-memory Spring Boot REST API built to practice layered architecture (`Controller -> Service -> Repository`), HTTP method semantics, status codes, and JSON serialization/deserialization with Jackson.

## Tech Stack
- **Java** (Spring Boot Web)
- **In-Memory Storage:** `ConcurrentHashMap` (seeded with 3 default courses)
- **API Testing:** Postman

## Architecture
- `Course`: Model class (`courseId`, `courseName`, `duration`). Uses wrapper type `Integer` for `duration` so partial updates (`PATCH`) distinguish omitted fields from zero values.
- `CourseRepository`: Thread-safe in-memory data store backed by `ConcurrentHashMap`.
- `CourseService`: Business logic layer handling duplicate checks, partial update null-guards, and case-insensitive name filtering.
- `CourseController`: REST endpoints under `/api/course` returning explicit HTTP status codes via `ResponseEntity`.

## API Endpoints

| Method | Endpoint | Description | Request Body / Params | Success Status |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/api/course/all` | Fetch all courses | None | `200 OK` |
| `GET` | `/api/course/{id}` | Fetch a course by ID | Path variable `id` | `200 OK` (`404` if missing) |
| `GET` | `/api/course/filter?name=` | Filter courses by name | Optional query param `name` | `200 OK` |
| `POST` | `/api/course/add` | Create a new course | JSON `{ "courseId", "courseName", "duration" }` | `201 Created` (`409` if ID exists) |
| `PUT` | `/api/course/update/{id}` | Full replacement of a course | Path `id` + full JSON body | `200 OK` (`404` if missing) |
| `PATCH` | `/api/course/update/{id}` | Partial update of a course | Path `id` + partial JSON body | `200 OK` (`404` if missing) |
| `DELETE` | `/api/course/delete/{id}` | Delete a course by ID | Path variable `id` | `200 OK` (`404` if missing) |

## Sample Requests

**Add a Course (`POST /api/course/add`)**
```json
{
  "courseId": 4,
  "courseName": "Spring Security",
  "duration": 25
}
```

**Partial Update (`PATCH /api/course/update/4`)**
```json
{
  "courseId": 4,
  "courseName": "Security"
}
```

## How to Run
1. Clone the repository and open it in IntelliJ IDEA.
2. Run `CoursesiteApplication.java` (starts on `http://localhost:8080`).
3. Test endpoints in Postman using the table above.