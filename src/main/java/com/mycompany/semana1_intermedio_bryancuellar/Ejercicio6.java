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

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean seguir = true;

        while (seguir) {
            System.out.println("Ingrese la cantidad de estudiantes:");
            try {
                int n = scanner.nextInt();
                double[] notas = new double[n];
                double suma = 0;
                double max = Double.MIN_VALUE;
                double min = Double.MAX_VALUE;

                for (int i = 0; i < n; i++) {
                    System.out.print("Nota del estudiante " + (i + 1) + ": ");
                    notas[i] = scanner.nextDouble();
                    suma += notas[i];
                    if (notas[i] > max) max = notas[i];
                    if (notas[i] < min) min = notas[i];
                }

                System.out.println("Promedio general: " + (suma / n));
                System.out.println("Nota mas alta: " + max);
                System.out.println("Nota mas baja: " + min);

                System.out.println("Desea ingresar otro grupo? (si/no):");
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
