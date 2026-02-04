package net.Calculator.springboot.Calculator.model;

public class Calculator {

    private String firstInput;
    private String secondInput;
    private String result;
    private String operation; // + - * %

     public Calculator() {
    }

    public Calculator(String firstInput, String secondInput, String result, String operation) {
        this.firstInput = firstInput;
        this.secondInput = secondInput;
        this.result = result;
        this.operation = operation;
    }

    public String getFirstInput() {
        return firstInput;
    }

    public void setFirstInput(String firstInput) {
        this.firstInput = firstInput;
    }

    public String getSecondInput() {
        return secondInput;
    }

    public void setSecondInput(String secondInput) {
        this.secondInput = secondInput;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }
}
