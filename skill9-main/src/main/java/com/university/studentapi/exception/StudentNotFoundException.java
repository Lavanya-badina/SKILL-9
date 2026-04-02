package com.university.studentapi.exception;

public class StudentNotFoundException extends RuntimeException {

    private final int studentId;

    public StudentNotFoundException(int studentId) {
        super("Student not found with ID: " + studentId);
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }
}
