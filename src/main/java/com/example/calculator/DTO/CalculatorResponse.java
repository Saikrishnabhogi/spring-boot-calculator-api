package com.example.calculator.DTO;

public class CalculatorResponse {

    private int result;

    public CalculatorResponse(int result){
        this.result=result;
    }

    public int getResult(){
        return result;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
