# Calculadora Java con Refactorings por Ramas

Este repositorio usa una calculadora de consola en Java como ejemplo de refactoring incremental. La idea es poder comparar una version base con distintas mejoras aplicadas en ramas separadas.

## Estructura de ramas

- `main`: version base de la calculadora.
- `refactor/operation-enum`: reemplaza opciones numericas por un `enum` para representar operaciones.
- `refactor/extract-services`: separa la logica de calculo y la interaccion por consola en clases distintas.
- `refactor/add-tests`: agrega pruebas unitarias y configuracion de testing con JUnit 5.

## Orden recomendado para revisar

1. `main`
2. `refactor/operation-enum`
3. `refactor/extract-services`
4. `refactor/add-tests`

## Archivos principales

- `src/main/java/org/example/Main.java`: punto de entrada.
- `src/main/java/org/example/Calculator.java`: logica de calculo a partir de `refactor/extract-services`.
- `src/main/java/org/example/CalculatorApp.java`: flujo de consola a partir de `refactor/extract-services`.
- `src/main/java/org/example/Operation.java`: definicion de operaciones a partir de `refactor/operation-enum`.
- `src/test/java/org/example/CalculatorTest.java`: pruebas unitarias en `refactor/add-tests`.

## Ejecucion

Si tienes Maven instalado:

```bash
mvn compile
mvn test
```

Si no tienes Maven instalado, puedes compilar las clases principales con:

```bash
javac -d out src/main/java/org/example/*.java
```

## Comparar cambios entre ramas

Ejemplos utiles:

```bash
git diff main..refactor/operation-enum
git diff refactor/operation-enum..refactor/extract-services
git diff refactor/extract-services..refactor/add-tests
```
