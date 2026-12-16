package com.example.dtoDemo.Exception;


import java.time.LocalDateTime;
import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.dtoDemo.DTO.ExceptionResponseDto;
import com.example.dtoDemo.DTO.ValidationExceptionResponseDto;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
@ControllerAdvice
public class GlobalExceptionHandler {
   
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionResponseDto> handleDuplicateResourceException(DuplicateResourceException ex, HttpServletRequest request)
    {
        ExceptionResponseDto rsp=new ExceptionResponseDto(
            LocalDateTime.now(),
            ex.getMessage(),
            HttpStatus.NOT_FOUND.value(),
            HttpStatus.NOT_FOUND.getReasonPhrase(),
            request.getRequestURI()
        );
        return ResponseEntity
        .status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(rsp);
    }
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponseDto> handleRuntimeException(RuntimeException ex, HttpServletRequest request)
    {
        ExceptionResponseDto rsp=new ExceptionResponseDto(
            LocalDateTime.now(),
            ex.getMessage(),
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
            request.getRequestURI()
        );
        return ResponseEntity
        .status(500)
        .body(rsp);
    }
   
    @ExceptionHandler(ResourceNotFOundException.class)
    public ResponseEntity<ExceptionResponseDto> handleResourceNotFoundException(ResourceNotFOundException ex,HttpServletRequest request)
    {
        ExceptionResponseDto rsp=new ExceptionResponseDto(
            LocalDateTime.now(),
            ex.getMessage(),
            HttpStatus.NOT_FOUND.value(),
            HttpStatus.NOT_FOUND.getReasonPhrase(),
            request.getRequestURI()
        );
        return ResponseEntity
        .status(404)
        .body(rsp);
    }
     @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDto> handleGeneralException(Exception ex, HttpServletRequest request )
    {
        ExceptionResponseDto rsp=new ExceptionResponseDto(
            LocalDateTime.now(),
            ex.getMessage(),
            HttpStatus.CONFLICT.value(),
            HttpStatus.CONFLICT.getReasonPhrase(),
            request.getRequestURI()
        );
        return ResponseEntity
        .status(HttpStatus.CONFLICT)
        .body(rsp);
    }
     @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationExceptionResponseDto> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request )
    {       
        HashMap<String, String> fieldErrors=new HashMap<>();
        ex.getBindingResult()
        .getFieldErrors()
        .forEach(fieldError->fieldErrors.put(fieldError.getField(), fieldError.getDefaultMessage()));
        ValidationExceptionResponseDto rsp=new ValidationExceptionResponseDto(
            LocalDateTime.now(),
            "Validation failed",
            HttpStatus.BAD_REQUEST.value(),
            HttpStatus.BAD_REQUEST.getReasonPhrase(),
            request.getRequestURI(),
            fieldErrors
        );
        return ResponseEntity
        .status(HttpStatus.BAD_REQUEST)
        .body(rsp);
    }
}
    