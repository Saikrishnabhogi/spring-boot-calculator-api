package com.example.calculator;

import com.example.calculator.exception.InvalidCalculationException;
import com.example.calculator.service.CalculatorService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorServiceTest {

    private final CalculatorService calculatorService=new CalculatorService();
     @Test
    void testAdd(){
         int a=10;
         int b=20;

         assertEquals(30,calculatorService.add(a,b));
     }

     @Test
    void testSubtract(){
         int a=20;
         int b=10;

         assertEquals(10,calculatorService.subtract(a,b));
     }

     @Test
    void testMultiply(){
         int a=5;
         int b=2;

         assertEquals(10,calculatorService.multiply(a,b));
     }

     @Test
    void testDivide(){
         int a=10;
         int b=5;

         assertEquals(2,calculatorService.divide(a,b));
     }
    @Test
    void testDivideByZero() {

        int a = 10;
        int b = 0;

        assertThrows(
                InvalidCalculationException.class,
                () -> calculatorService.divide(a, b)
        );
    }
}
