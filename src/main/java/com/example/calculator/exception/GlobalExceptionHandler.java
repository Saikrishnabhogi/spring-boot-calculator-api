package com.example.calculator.exception;

import com.example.calculator.DTO.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCalculationException.class)
    public ResponseEntity<ErrorResponse> handleCalculationException(
            InvalidCalculationException ex){
       ErrorResponse error=new ErrorResponse(
               ex.getMessage(),
               HttpStatus.BAD_REQUEST.value());
       return ResponseEntity
               .badRequest()
               .body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex ){
        String message=ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage();
        ErrorResponse error=new ErrorResponse(message,HttpStatus.BAD_REQUEST.value());
        return ResponseEntity
                .badRequest()
                .body(error);
    }
}
