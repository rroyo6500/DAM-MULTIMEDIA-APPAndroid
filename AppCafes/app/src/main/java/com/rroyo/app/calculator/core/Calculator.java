package com.rroyo.app.calculator.core;

import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private List<Double> numbers = new ArrayList<>();
    private List<String> operands = new ArrayList<>();

    public Calculator() {
    }

    public void addNumber(int number) {
        numbers.add(number);
    }

    public void addOperand(String operand) {
        operands.add(operand);
    }

    public double calculate() {

        //TODO: Calculation logic

        return 0;
    }

}
