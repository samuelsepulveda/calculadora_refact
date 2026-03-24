package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutarCalculadora(scanner);
        scanner.close();
    }

    private static void ejecutarCalculadora(Scanner scanner) {
        mostrarTitulo();
        while (true) {
            Operation operation = leerOperacion(scanner);
            if (debeSalir(operation)) {
                finalizarAplicacion();
                return;
            }
            procesarOperacion(scanner, operation);
        }
    }

    private static boolean debeSalir(Operation operation) {
        return operation == Operation.EXIT;
    }

    private static void finalizarAplicacion() {
        mostrarMensaje("Aplicacion finalizada.");
    }

    private static void procesarOperacion(Scanner scanner, Operation operation) {
        double numero1 = leerNumero(scanner, "Ingresa el primer numero: ");
        double numero2 = leerNumero(scanner, "Ingresa el segundo numero: ");

        if (esDivisionPorCero(operation, numero2)) {
            mostrarMensaje("No se puede dividir por cero.");
            return;
        }

        double resultado = obtenerResultado(numero1, numero2, operation);
        mostrarResultado(resultado);
        mostrarSeparador();
    }

    private static Operation leerOperacion(Scanner scanner) {
        while (true) {
            mostrarMenu();
            int opcion = leerOpcion(scanner);
            try {
                return Operation.fromOption(opcion);
            } catch (IllegalArgumentException exception) {
                mostrarMensaje("Debes seleccionar una opcion valida del menu.");
            }
        }
    }

    private static double leerNumero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException exception) {
                mostrarMensaje("Debes ingresar un numero valido.");
                scanner.nextLine();
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("Menu de opciones:");
        for (Operation operation : Operation.values()) {
            System.out.println(operation.getOption() + ". " + operation.getDescription());
        }
    }

    private static int leerOpcion(Scanner scanner) {
        while (true) {
            System.out.print("Selecciona una opcion: ");
            try {
                return scanner.nextInt();
            } catch (InputMismatchException exception) {
                mostrarMensaje("Debes ingresar un numero entero para la opcion.");
                scanner.nextLine();
            }
        }
    }

    private static boolean esDivisionPorCero(Operation operation, double numero2) {
        return operation == Operation.DIVIDE && numero2 == 0;
    }

    private static double obtenerResultado(double numero1, double numero2, Operation operation) {
        switch (operation) {
            case ADD:
                return sumar(numero1, numero2);
            case SUBTRACT:
                return restar(numero1, numero2);
            case MULTIPLY:
                return multiplicar(numero1, numero2);
            case DIVIDE:
                return dividir(numero1, numero2);
            default:
                throw new IllegalArgumentException("Operacion no soportada: " + operation);
        }
    }

    private static double sumar(double numero1, double numero2) {
        return numero1 + numero2;
    }

    private static double restar(double numero1, double numero2) {
        return numero1 - numero2;
    }

    private static double multiplicar(double numero1, double numero2) {
        return numero1 * numero2;
    }

    private static double dividir(double numero1, double numero2) {
        return numero1 / numero2;
    }

    private static void mostrarTitulo() {
        System.out.println("Calculadora basica de consola");
    }

    private static void mostrarResultado(double resultado) {
        System.out.println("Resultado: " + resultado);
    }

    private static void mostrarSeparador() {
        mostrarMensaje("");
    }

    private static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
