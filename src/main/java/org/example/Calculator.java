package org.example;

public class Calculator {
    public double calculate(double leftOperand, double rightOperand, Operation operation) {
        switch (operation) {
            case ADD:
                return add(leftOperand, rightOperand);
            case SUBTRACT:
                return subtract(leftOperand, rightOperand);
            case MULTIPLY:
                return multiply(leftOperand, rightOperand);
            case DIVIDE:
                return divide(leftOperand, rightOperand);
            default:
                throw new IllegalArgumentException("Operacion no soportada: " + operation);
        }
    }

    public boolean isDivisionByZero(Operation operation, double rightOperand) {
        return operation == Operation.DIVIDE && rightOperand == 0;
    }

    private double add(double leftOperand, double rightOperand) {
        return leftOperand + rightOperand;
    }

    private double subtract(double leftOperand, double rightOperand) {
        return leftOperand - rightOperand;
    }

    private double multiply(double leftOperand, double rightOperand) {
        return leftOperand * rightOperand;
    }

    private double divide(double leftOperand, double rightOperand) {
        return leftOperand / rightOperand;
    }
}
