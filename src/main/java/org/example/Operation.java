package org.example;

public enum Operation {
    EXIT(0, "Salir"),
    ADD(1, "Sumar dos numeros"),
    SUBTRACT(2, "Restar dos numeros"),
    MULTIPLY(3, "Multiplicar dos numeros"),
    DIVIDE(4, "Dividir dos numeros");

    private final int option;
    private final String description;

    Operation(int option, String description) {
        this.option = option;
        this.description = description;
    }

    public int getOption() {
        return option;
    }

    public String getDescription() {
        return description;
    }

    public static Operation fromOption(int option) {
        for (Operation operation : values()) {
            if (operation.option == option) {
                return operation;
            }
        }
        throw new IllegalArgumentException("Operacion no soportada: " + option);
    }
}
