package com.example.calculator.service;

import com.example.calculator.exception.InvalidCalculationException;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public int add(int a,int b){
        return a+b;
    }
    public  int subtract(int a, int b){
        return a-b;
    }
    public int multiply(int a, int b){
        return a*b;
    }
    public int divide(int a, int b){
        if(b==0){
            throw new InvalidCalculationException("Cannot be divide by 0");
        }
        return a/b;
    }
}
