# Skill 9 - Global Exception Handling using @ControllerAdvice

## Course: 24SDCS02 - Full Stack Application Development

---

## Project Structure

```
src/main/java/com/university/studentapi/
├── StudentApiApplication.java          → Main Spring Boot entry point
├── controller/
│   └── StudentController.java          → REST endpoint /student/{id}
├── exception/
│   ├── StudentNotFoundException.java   → Custom exception (Task 1)
│   └── InvalidInputException.java      → Second custom exception (Task 5)
├── handler/
│   └── GlobalExceptionHandler.java     → @ControllerAdvice handler (Task 3, 4, 5)
└── model/
    ├── Student.java                    → Student entity
    └── ErrorResponse.java              → Structured JSON error response (Task 6)
```

---

## How to Run

```bash
mvn spring-boot:run
```

Server starts at: `http://localhost:8080`

---

## Postman Testing (Tasks 7 & 8)

### Task 7 – Valid student IDs
| Request | Expected |
|---------|----------|
| GET `http://localhost:8080/student/1` | 200 OK – Alice Johnson |
| GET `http://localhost:8080/student/2` | 200 OK – Bob Smith |
| GET `http://localhost:8080/student/3` | 200 OK – Carol White |

### Task 7 – Invalid student ID (StudentNotFoundException)
| Request | Expected |
|---------|----------|
| GET `http://localhost:8080/student/99` | 404 NOT FOUND |

**Response body:**
```json
{
  "timestamp": "2024-01-01T10:00:00",
  "message": "Student not found with ID: 99",
  "statusCode": 404,
  "error": "Student Not Found"
}
```

### Task 8 – Invalid input format (InvalidInputException)
| Request | Expected |
|---------|----------|
| GET `http://localhost:8080/student/abc` | 400 BAD REQUEST |

**Response body:**
```json
{
  "timestamp": "2024-01-01T10:00:00",
  "message": "Invalid student ID format: 'abc'. Please provide a numeric ID.",
  "statusCode": 400,
  "error": "Invalid Input"
}
```

---

## Key Annotations Used

| Annotation | Purpose |
|------------|---------|
| `@ControllerAdvice` | Marks GlobalExceptionHandler as a global handler |
| `@ExceptionHandler` | Maps specific exception types to handler methods |
| `@RestController` | REST controller for StudentController |
| `@PathVariable` | Binds URL path segment to method parameter |
