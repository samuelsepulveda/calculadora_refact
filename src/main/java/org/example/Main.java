package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final int OPCION_SALIR = 0;
    private static final int OPCION_SUMAR = 1;
    private static final int OPCION_RESTAR = 2;
    private static final int OPCION_MULTIPLICAR = 3;
    private static final int OPCION_DIVIDIR = 4;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutarCalculadora(scanner);
        scanner.close();
    }

    private static void ejecutarCalculadora(Scanner scanner) {
        mostrarTitulo();
        while (true) {
            int opcion = leerOperacion(scanner);
            if (debeSalir(opcion)) {
                finalizarAplicacion();
                return;
            }
            procesarOperacion(scanner, opcion);
        }
    }

    private static boolean debeSalir(int opcion) {
        return opcion == OPCION_SALIR;
    }

    private static void finalizarAplicacion() {
        mostrarMensaje("Aplicacion finalizada.");
    }

    private static void procesarOperacion(Scanner scanner, int opcion) {
        double numero1 = leerNumero(scanner, "Ingresa el primer numero: ");
        double numero2 = leerNumero(scanner, "Ingresa el segundo numero: ");

        if (esDivisionPorCero(opcion, numero2)) {
            mostrarMensaje("No se puede dividir por cero.");
            return;
        }

        double resultado = obtenerResultado(numero1, numero2, opcion);
        mostrarResultado(resultado);
        mostrarSeparador();
    }

    private static int leerOperacion(Scanner scanner) {
        while (true) {
            mostrarMenu();
            int opcion = leerOpcion(scanner);
            if (esOperacionValida(opcion)) {
                return opcion;
            }
            mostrarMensaje("Debes seleccionar una opcion valida del menu.");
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
        System.out.println("1. Sumar dos numeros");
        System.out.println("2. Restar dos numeros");
        System.out.println("3. Multiplicar dos numeros");
        System.out.println("4. Dividir dos numeros");
        System.out.println("0. Salir");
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

    private static boolean esOperacionValida(int opcion) {
        return opcion >= OPCION_SALIR && opcion <= OPCION_DIVIDIR;
    }

    private static boolean esDivisionPorCero(int opcion, double numero2) {
        return opcion == OPCION_DIVIDIR && numero2 == 0;
    }

    private static double obtenerResultado(double numero1, double numero2, int opcion) {
        switch (opcion) {
            case OPCION_SUMAR:
                return sumar(numero1, numero2);
            case OPCION_RESTAR:
                return restar(numero1, numero2);
            case OPCION_MULTIPLICAR:
                return multiplicar(numero1, numero2);
            case OPCION_DIVIDIR:
                return dividir(numero1, numero2);
            default:
                throw new IllegalArgumentException("Operacion no soportada: " + opcion);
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
