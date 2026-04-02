package com.university.studentapi.controller;

import com.university.studentapi.exception.InvalidInputException;
import com.university.studentapi.exception.StudentNotFoundException;
import com.university.studentapi.model.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    // In-memory student data store
    private static final Map<Integer, Student> studentDB = new HashMap<>();

    static {
        studentDB.put(1, new Student(1, "Alice Johnson", "Computer Science", 3.8));
        studentDB.put(2, new Student(2, "Bob Smith", "Electronics", 3.5));
        studentDB.put(3, new Student(3, "Carol White", "Mechanical Engineering", 3.9));
    }

    /**
     * Task 2: GET /student/{id} - retrieves student info,
     * throws StudentNotFoundException for invalid IDs.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable String id) {

        // Task 5: Trigger InvalidInputException if id is not a number
        int studentId;
        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException(
                "Invalid student ID format: '" + id + "'. Please provide a numeric ID."
            );
        }

        Student student = studentDB.get(studentId);

        if (student == null) {
            throw new StudentNotFoundException(studentId);
        }

        return ResponseEntity.ok(student);
    }
}
