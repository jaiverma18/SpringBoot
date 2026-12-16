package com.example.dtoDemo.DTO;

import java.time.LocalDateTime;
import java.util.Map;

public class ValidationExceptionResponseDto {
    private LocalDateTime timeStamp;
    private String message;
    private int statusode;
    private String errorName;
    private String path;
    private Map<String, String> fieldErrors;
    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }
    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public int getStatusode() {
        return statusode;
    }
    public void setStatusode(int statusode) {
        this.statusode = statusode;
    }
    public String getErrorName() {
        return errorName;
    }
    public void setErrorName(String errorName) {
        this.errorName = errorName;
    }
    public String getPath() {
        return path;
    }
    public void setPath(String path) {
        this.path = path;
    }
    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }
    public void setFieldErrors(Map<String, String> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }
    public ValidationExceptionResponseDto(LocalDateTime timeStamp, String message, int statusode, String errorName,
            String path, Map<String, String> fieldErrors) {
        this.timeStamp = timeStamp;
        this.message = message;
        this.statusode = statusode;
        this.errorName = errorName;
        this.path = path;
        this.fieldErrors = fieldErrors;
    }
}
