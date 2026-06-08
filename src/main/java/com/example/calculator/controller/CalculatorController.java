package com.example.calculator.controller;

import com.example.calculator.DTO.CalculatorRequest;
import com.example.calculator.DTO.CalculatorResponse;
import com.example.calculator.service.CalculatorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(
        name = "Calculator APIs",
        description = "REST APIs for performing arithmetic operations"
)
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }
    @Operation(
            summary = "Add Numbers",
            description = "Returns the sum of two input numbers"
    )
    @GetMapping("/add")
    public CalculatorResponse add(
            @RequestParam int a,
            @RequestParam int b) {

        int result = calculatorService.add(a, b);
        return new CalculatorResponse(result);
    }
    @Operation(
            summary = "Add Numbers",
            description = "Accepts a request body and returns the sum of two numbers"
    )
    @PostMapping("/add")
    public CalculatorResponse addPost(
            @Valid @RequestBody CalculatorRequest request
            ){
        int result=calculatorService.add(
                request.getA(),
                request.getB()
        );
        return new CalculatorResponse(result);
    }

    @Operation(
            summary = "Subtract Numbers",
            description = "Returns the difference between two input numbers"
    )
    @GetMapping("/subtract")
    public CalculatorResponse subtract(
            @RequestParam int a,
            @RequestParam int b){
        int result=  calculatorService.subtract(a,b);
        return new CalculatorResponse(result);
    }

    @Operation(
            summary = "Subtract Numbers",
            description = "Accepts a request body and returns the difference of two numbers"
    )
    @PostMapping("/subtract")
    public CalculatorResponse subtract(
            @Valid @RequestBody CalculatorRequest request
    ){
        int result=calculatorService.subtract(
                request.getA(),
                request.getB()
        );
        return new CalculatorResponse(result);
    }

    @Operation(
            summary = "Multiply Numbers",
            description = "Returns the product of two input numbers"
    )
    @GetMapping("/multiply")
    public CalculatorResponse multiply(
            @RequestParam int a,
            @RequestParam int b){
        int result=calculatorService.multiply(a,b);
        return new CalculatorResponse(result);
    }

    @Operation(
            summary = "Multiply Numbers",
            description = "Accepts a request body and returns the product of two numbers"
    )
    @PostMapping("/multiply")
    public CalculatorResponse multiply(
            @Valid @RequestBody CalculatorRequest request
    ){
        int result=calculatorService.multiply(
                request.getA(),
                request.getB()
        );
        return new CalculatorResponse(result);
    }

    @Operation(
            summary = "Divide Numbers",
            description = "Returns the quotient of two input numbers and validates divide-by-zero scenarios"
    )
    @GetMapping("/divide")
    public CalculatorResponse divide(
            @RequestParam int a,
            @RequestParam int b){
        int result= calculatorService.divide(a,b);
        return new CalculatorResponse(result);
    }

    @Operation(
            summary = "Divide Numbers",
            description = "Accepts a request body and returns the quotient of two numbers. Throws an exception when the divisor is zero"
    )
    @PostMapping("/divide")
    public CalculatorResponse divide(
            @Valid @RequestBody CalculatorRequest request
    ){
        int result=calculatorService.divide(
                request.getA(),
                request.getB()
        );
        return new CalculatorResponse(result);
    }
}