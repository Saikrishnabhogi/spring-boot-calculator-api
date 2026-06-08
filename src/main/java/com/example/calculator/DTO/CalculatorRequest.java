package com.example.calculator.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CalculatorRequest {
    @NotNull(message = "Required a")
    private Integer a;
    @NotNull(message = "Required b")
    private Integer b;

    public Integer getA() {
        return a;
    }

    public Integer getB() {
        return b;
    }

    public void setA(Integer a) {
        this.a = a;
    }

    public void setB(Integer b) {
        this.b = b;
    }
}
