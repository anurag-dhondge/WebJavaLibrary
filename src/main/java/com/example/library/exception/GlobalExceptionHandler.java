package com.example.library.exception;

import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity handleNotFound(ResourceNotFoundException ex) {
	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
	            "timestamp", LocalDateTime.now().toString(),
	            "status", 404,
	            "error", "Not Found",
	            "message", ex.getMessage()
	    ));
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity handleBadRequest(IllegalArgumentException ex) {
	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
	            "timestamp", LocalDateTime.now().toString(),
	            "status", 400,
	            "error", "Bad Request",
	            "message", ex.getMessage()
	 
        ));
    }
}