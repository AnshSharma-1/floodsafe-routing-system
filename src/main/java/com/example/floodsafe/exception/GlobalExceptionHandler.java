package com.example.floodsafe.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            RouteNotFoundException.class
    )
    public ResponseEntity<Map<String, String>>
    handleRouteNotFound(
            RouteNotFoundException ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put("error",
                ex.getMessage());

        return new ResponseEntity<>(
                error,
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>>
    handleGeneralException(
            Exception ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put(
                "error",
                ex.getMessage()
        );

        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}