package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculatorApp {
    private final Scanner scanner;
    private final Calculator calculator;

    public CalculatorApp(Scanner scanner, Calculator calculator) {
        this.scanner = scanner;
        this.calculator = calculator;
    }

    public void run() {
        showTitle();
        while (true) {
            Operation operation = readOperation();
            if (mustExit(operation)) {
                finishApplication();
                return;
            }
            processOperation(operation);
        }
    }

    private boolean mustExit(Operation operation) {
        return operation == Operation.EXIT;
    }

    private void finishApplication() {
        showMessage("Aplicacion finalizada.");
    }

    private void processOperation(Operation operation) {
        double firstNumber = readNumber("Ingresa el primer numero: ");
        double secondNumber = readNumber("Ingresa el segundo numero: ");

        if (calculator.isDivisionByZero(operation, secondNumber)) {
            showMessage("No se puede dividir por cero.");
            return;
        }

        double result = calculator.calculate(firstNumber, secondNumber, operation);
        showResult(result);
        showSeparator();
    }

    private Operation readOperation() {
        while (true) {
            showMenu();
            int option = readOption();
            try {
                return Operation.fromOption(option);
            } catch (IllegalArgumentException exception) {
                showMessage("Debes seleccionar una opcion valida del menu.");
            }
        }
    }

    private double readNumber(String message) {
        while (true) {
            System.out.print(message);
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException exception) {
                showMessage("Debes ingresar un numero valido.");
                scanner.nextLine();
            }
        }
    }

    private int readOption() {
        while (true) {
            System.out.print("Selecciona una opcion: ");
            try {
                return scanner.nextInt();
            } catch (InputMismatchException exception) {
                showMessage("Debes ingresar un numero entero para la opcion.");
                scanner.nextLine();
            }
        }
    }

    private void showTitle() {
        System.out.println("Calculadora basica de consola");
    }

    private void showMenu() {
        System.out.println();
        System.out.println("Menu de opciones:");
        for (Operation operation : Operation.values()) {
            System.out.println(operation.getOption() + ". " + operation.getDescription());
        }
    }

    private void showResult(double result) {
        System.out.println("Resultado: " + result);
    }

    private void showSeparator() {
        showMessage("");
    }

    private void showMessage(String message) {
        System.out.println(message);
    }
}
