/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_bryancuellar;
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean bucle = true;

        while (bucle) {
            System.out.println("\nCalculadora LBJ\n");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.println("5. Potencia");
            System.out.println("6. Raiz cuadrada");
            System.out.println("7. Salir");
            System.out.print("Presione un numero: ");
            String menu = scanner.next();

            switch (menu) {
                case "1":
                    try {
                        System.out.print("Ingrese el primer numero: ");
                        double a = scanner.nextDouble();
                        System.out.print("Ingrese el segundo numero: ");
                        double b = scanner.nextDouble();
                        System.out.println("Resultado: " + (a + b));
                    } catch (Exception e) {
                        System.out.println("Entrada invalida.");
                        scanner.next(); // limpiar buffer
                    }
                    break;

                case "2":
                    try {
                        System.out.print("Ingrese el primer numero: ");
                        double a = scanner.nextDouble();
                        System.out.print("Ingrese el segundo numero: ");
                        double b = scanner.nextDouble();
                        System.out.println("Resultado: " + (a - b));
                    } catch (Exception e) {
                        System.out.println("Entrada invalida.");
                        scanner.next();
                    }
                    break;

                case "3":
                    try {
                        System.out.print("Ingrese el primer numero: ");
                        double a = scanner.nextDouble();
                        System.out.print("Ingrese el segundo numero: ");
                        double b = scanner.nextDouble();
                        System.out.println("Resultado: " + (a * b));
                    } catch (Exception e) {
                        System.out.println("Entrada invalida.");
                        scanner.next();
                    }
                    break;

                case "4":
                    try {
                        System.out.print("Ingrese el dividendo: ");
                        double a = scanner.nextDouble();
                        System.out.print("Ingrese el divisor: ");
                        double b = scanner.nextDouble();
                        if (b != 0) {
                            System.out.println("Resultado: " + (a / b));
                        } else {
                            System.out.println("No se puede dividir entre cero.");
                        }
                    } catch (Exception e) {
                        System.out.println("Entrada invalida.");
                        scanner.next();
                    }
                    break;

                case "5":
                    try {
                        System.out.print("Ingrese la base: ");
                        double base = scanner.nextDouble();
                        System.out.print("Ingrese el exponente: ");
                        double exp = scanner.nextDouble();
                        System.out.println("Resultado: " + Math.pow(base, exp));
                    } catch (Exception e) {
                        System.out.println("Entrada invalida.");
                        scanner.next();
                    }
                    break;

                case "6":
                    try {
                        System.out.print("Ingrese el numero: ");
                        double num = scanner.nextDouble();
                        if (num >= 0) {
                            System.out.println("Resultado: " + Math.sqrt(num));
                        } else {
                            System.out.println("No se puede calcular la raiz cuadrada de un numero negativo.");
                        }
                    } catch (Exception e) {
                        System.out.println("Entrada invalida.");
                        scanner.next();
                    }
                    break;

                case "7":
                    System.out.println("Gracias por usar la calculadora.");
                    bucle = false;
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }
        }

        scanner.close();
    }
}