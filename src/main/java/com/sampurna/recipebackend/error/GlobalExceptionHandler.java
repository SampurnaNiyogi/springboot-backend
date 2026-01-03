package com.sampurna.recipebackend.error;

import com.sampurna.recipebackend.exception.ServiceDownException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(HttpServletRequest request) {
        //Error Response is created
        String message = "Validation Failed";
        String path = request.getRequestURI();
        int status = 400;
        ErrorResponse errorResponse = new ErrorResponse(message, path, status);

        // Return the response entity with the 400 status code
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = ServiceDownException.class)
    public ResponseEntity<ErrorResponse> handleServiceDownException(HttpServletRequest request) {
        String message = "Service Down";
        String path = request.getRequestURI();
        int status = 503;
        ErrorResponse errorResponse = new ErrorResponse(message, path, status);
        return new ResponseEntity<>(errorResponse, HttpStatus.SERVICE_UNAVAILABLE);
    }
}
