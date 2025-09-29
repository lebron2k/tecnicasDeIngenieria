/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_bryancuellar;

/**
 *
 * @author bryan
 */
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean seguir = true;

        while (seguir) {
            System.out.println("Ingrese la cantidad de terminos de Fibonacci:");
            try {
                int n = scanner.nextInt();
                int a = 0, b = 1;

                System.out.print("Serie: ");
                for (int i = 0; i < n; i++) {
                    System.out.print(a + " ");
                    int siguiente = a + b;
                    a = b;
                    b = siguiente;
                }
                System.out.println("\nDesea generar otra serie? (si/no):");
                String respuesta = scanner.next();
                if (!respuesta.equalsIgnoreCase("si")) seguir = false;

            } catch (Exception e) {
                System.out.println("Entrada invalida. Solo numeros enteros.");
                scanner.next();
            }
        }
        scanner.close();
    }
}
