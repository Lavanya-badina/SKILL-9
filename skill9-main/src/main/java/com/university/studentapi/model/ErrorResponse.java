package com.university.studentapi.model;

import java.time.LocalDateTime;

public class ErrorResponse {
    private LocalDateTime timestamp;
    private String message;
    private int statusCode;
    private String error;

    public ErrorResponse() {}

    public ErrorResponse(LocalDateTime timestamp, String message, int statusCode, String error) {
        this.timestamp = timestamp;
        this.message = message;
        this.statusCode = statusCode;
        this.error = error;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public int getStatusCode() { return statusCode; }
    public void setStatusCode(int statusCode) { this.statusCode = statusCode; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
}
