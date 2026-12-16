package com.example.dtoDemo.DTO;

import java.time.LocalDateTime;

public class ExceptionResponseDto {
    private LocalDateTime timeStamp;
    private String message;
    private int statusode;
    private String errorName;
    private String path;
    public ExceptionResponseDto(LocalDateTime timeStamp, String message, int statusode, String errorName, String path) {
        this.timeStamp = timeStamp;
        this.message = message;
        this.statusode = statusode;
        this.errorName = errorName;
        this.path = path;
    }
    public String getPath() {
        return path;
    }
    public void setPath(String path) {
        this.path = path;
    }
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
}
