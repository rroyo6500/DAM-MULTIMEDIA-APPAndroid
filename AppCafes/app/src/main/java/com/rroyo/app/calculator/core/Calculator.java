package com.rroyo.app.calculator.core;

import java.util.ArrayList;
import java.util.List;

public class Calculator {

    public static final String PLUS = "+";
    public static final String SUB = "-";
    public static final String MULT = "*";
    public static final String DIV = "/";

    public static final String EXP = "^";

    private List<Double> numbers = new ArrayList<>();
    private List<String> operands = new ArrayList<>();

    public Calculator() {
    }

    public void addNumber(double number) {
        numbers.add(number);
    }

    public void addOperand(String operand) {
        operands.add(operand);
    }

    public double calculate() {
        double result = 0;

        for (int i = 0; i < operands.size(); i++) {
            try {
                String o = operands.get(i);

                double n1 = numbers.get(i);
                double n2 = numbers.get(i+1);

                if (o.equals(EXP)) {
                    result += Math.pow(n1, n2);
                    operands.remove(i);
                    numbers.remove(i);
                    numbers.remove(i+1);
                }

            } catch (IndexOutOfBoundsException ignored) {}
        }

        for (int i = 0; i < operands.size(); i++) {
            try {
                String o = operands.get(i);

                double n1 = numbers.get(i);
                double n2 = numbers.get(i+1);

                if (o.equals(MULT)) {
                    result += n1 * n2;
                    operands.remove(i);
                    numbers.remove(i);
                    numbers.remove(i+1);
                } else if (o.equals(DIV)) {
                    result += n1 / n2;
                    operands.remove(i);
                    numbers.remove(i);
                    numbers.remove(i+1);
                }

            } catch (IndexOutOfBoundsException ignored) {}
        }
        for (int i = 0; i < operands.size(); i++) {
            try {
                String o = operands.get(i);

                double n1 = numbers.get(i);
                double n2 = numbers.get(i+1);

                if (o.equals(PLUS)) {
                    result += n1 + n2;
                    operands.remove(i);
                    numbers.remove(i);
                    numbers.remove(i+1);
                } else if (o.equals(SUB)) {
                    result += n1 - n2;
                    operands.remove(i);
                    numbers.remove(i);
                    numbers.remove(i+1);
                }

            } catch (IndexOutOfBoundsException ignored) {}
        }

        return result;
    }

    public void clear() {
        numbers.clear();
        operands.clear();
    }

    public List<Double> getNumbers() {
        return List.copyOf(numbers);
    }

    public List<String> getOperands() {
        return List.copyOf(operands);
    }
}
