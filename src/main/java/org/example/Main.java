package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalculatorApp calculatorApp = new CalculatorApp(scanner, new Calculator());
        calculatorApp.run();
        scanner.close();
    }
}
