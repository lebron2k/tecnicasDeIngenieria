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

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean seguir = true;

        while (seguir) {
            System.out.println("Ingrese un numero para calcular su factorial:");
            try {
                int n = scanner.nextInt();
                long factorial = 1;

                for (int i = 1; i <= n; i++) {
                    factorial *= i;
                }

                System.out.println("Factorial de " + n + " es: " + factorial);
                System.out.println("Desea calcular otro factorial? (si/no):");
                String respuesta = scanner.next();
                if (!respuesta.equalsIgnoreCase("si")) seguir = false;

            } catch (Exception e) {
                System.out.println("Entrada invalida.");
                scanner.next();
            }
        }
        scanner.close();
    }
}
