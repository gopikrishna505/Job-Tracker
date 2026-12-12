package com.jobtracker.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<Map<String, String>> handleStatus(ResponseStatusException ex) {
	    String message = ex.getReason() != null ? ex.getReason() : "Request failed";
	    return ResponseEntity.status(ex.getStatusCode()).body(Map.of("error", message));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
	    String message = ex.getBindingResult().getFieldErrors().stream()
	            .findFirst()
	            .map(e -> e.getField() + " " + e.getDefaultMessage())
	            .orElse("Invalid request");
	    return ResponseEntity.badRequest().body(Map.of("error", message));
	}
}