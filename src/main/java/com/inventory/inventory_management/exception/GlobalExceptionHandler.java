package com.inventory.inventory_management.exception;

import com.inventory.inventory_management.dto.ErrorRespons;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {
//    public GlobalExceptionHandler(String message) {
//        super(message);
//    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorRespons> handleProductNotFound(
            ProductNotFoundException ex,
            HttpServletRequest request) {

        ErrorRespons respons = new ErrorRespons(
                Instant.now(),
                404,
                ex.getMessage(),
                request.getRequestURI(),
                Map.of()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(respons);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorRespons> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Map<String , String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(
                        error.getField(),
                        error.getDefaultMessage()
                ));

        ErrorRespons respons = new ErrorRespons(
                Instant.now(),
                404,
                "Validation Failed",
                request.getRequestURI(),
                errors
        );

        return ResponseEntity.badRequest().body(respons);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorRespons> handleStatus(
            ResponseStatusException ex,
            HttpServletRequest request) {

        ErrorRespons respons = new ErrorRespons(
                Instant.now(),
                ex.getStatusCode().value(),
                ex.getReason() == null ? "Request Failed" :
                        ex.getReason(),
                request.getRequestURI(),
                Map.of()
        );

        return ResponseEntity.status(ex.getStatusCode())
                .body(respons);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorRespons> handleInvalidJson(
            HttpMessageNotReadableException ex,
            HttpServletRequest request) {

        ErrorRespons respons = new ErrorRespons(
                Instant.now(),
                404,
                "Invalid or Unredable JSON request",
                request.getRequestURI(),
                Map.of()
        );

        return ResponseEntity.badRequest().body(respons);
   }
}
