package com.example.calculator.exception;

public class InvalidCalculationException extends RuntimeException{

    public InvalidCalculationException(String message){
        super(message);
    }
}
