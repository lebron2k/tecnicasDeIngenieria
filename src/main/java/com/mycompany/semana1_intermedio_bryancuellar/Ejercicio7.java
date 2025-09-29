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
import java.util.Random;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean jugar = true;

        while (jugar) {
            int secreto = random.nextInt(100) + 1;
            int intentos = 0;
            boolean acertado = false;

            System.out.println("Adivina el numero entre 1 y 100:");

            while (!acertado) {
                try {
                    int intento = scanner.nextInt();
                    intentos++;

                    if (intento > secreto) {
                        System.out.println("El es numero menos grande.");
                    } else if (intento < secreto) {
                        System.out.println("El numero es mas grande.");
                    } else {
                        System.out.println(" Lo lograste en " + intentos + " intentos.");
                        acertado = true;
                    }

                } catch (Exception e) {
                    System.out.println("Entrada invalida.");
                    scanner.next();
                }
            }

            System.out.println("Desea jugar otra vez? (si/no):");
            String respuesta = scanner.next();
            if (!respuesta.equalsIgnoreCase("si")) jugar = false;
        }

        scanner.close();
    }
}
