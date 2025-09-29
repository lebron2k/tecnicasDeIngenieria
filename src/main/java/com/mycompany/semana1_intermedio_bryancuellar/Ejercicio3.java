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

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean opcion = true;

        while (opcion) {
            System.out.println("Ingresa un numero para determinar si es primo:");
            try {
                int numero = scanner.nextInt();
                boolean esPrimo = true;

                if (numero <= 1) {
                    esPrimo = false;
                } else {
                    for (int i = 2; i <= Math.sqrt(numero); i++) {
                        if (numero % i == 0) {
                            esPrimo = false;
                            break;
                        }
                    }
                }

                if (esPrimo) {
                    System.out.println("Si es un numero primo");
                } else {
                    System.out.println("No es un numero primo");
                }

                System.out.println("Desea continuar (si/no):");
                String continuar = scanner.next();
                if (!continuar.equalsIgnoreCase("si")) {
                    opcion = false;
                }

            } catch (Exception e) {
                System.out.println("Solo se pueden ingresar numeros");
                scanner.next(); 
            }
        }

        scanner.close();
    }
}
