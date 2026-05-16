package com.htc.movieticketbooking.exception;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.htc.movieticketbooking.util.BaseResponse;
import com.htc.movieticketbooking.util.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseStructure<List<String>>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        ResponseStructure<List<String>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.BAD_REQUEST.value());
        response.setMessage("Validation failed");
        List<String> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());
        response.setData(errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

	
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleUserNotFoundException(UserNotFoundException ex) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    
    @ExceptionHandler(TheaterNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleTheaterNotFoundException(TheaterNotFoundException ex) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    
    @ExceptionHandler(ScreenNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleScreenNotFoundException(ScreenNotFoundException ex) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    
    @ExceptionHandler(ShowNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleShowNotFoundException(ShowNotFoundException ex) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    
    @ExceptionHandler(UserAlreadyPresentException.class)
    public ResponseEntity<ResponseStructure<String>> handleUserAlreadyPresentException(UserAlreadyPresentException ex) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleMovieNotFoundException(MovieNotFoundException ex) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ResponseStructure<String>> handleRuntimeException(RuntimeException ex) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(SeatsAlreadyCreatedException.class)
    public ResponseEntity<ResponseStructure<String>> handleSeatsExistenceException(SeatsAlreadyCreatedException ex) {
        return buildErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

   
    private ResponseEntity<ResponseStructure<String>> buildErrorResponse(String message, HttpStatus status) {
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatusCode(status.value());
        response.setMessage("Error occurred");
        response.setData(message);
        return ResponseEntity.status(status).body(response);
    }
}