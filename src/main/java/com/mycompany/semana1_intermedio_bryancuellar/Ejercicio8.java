/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana1_intermedio_bryancuellar;

/**
 *
 * @author bryan
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<Double> precios = new ArrayList<>();
        ArrayList<Integer> cantidades = new ArrayList<>();
        boolean activo = true;

        while (activo) {
            System.out.println("\nSistema de Inventario LBJ");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Calcular valor total del inventario");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            String opcion = scanner.next();

            switch (opcion) {
                case "1":
                    try {
                        System.out.print("Nombre del producto: ");
                        String nombre = scanner.next();
                        System.out.print("Precio: ");
                        double precio = scanner.nextDouble();
                        System.out.print("Cantidad: ");
                        int cantidad = scanner.nextInt();

                        nombres.add(nombre);
                        precios.add(precio);
                        cantidades.add(cantidad);

                        System.out.println("Producto registrado exitosamente.");
                    } catch (Exception e) {
                        System.out.println("Entrada invalida.");
                        scanner.next();
                    }
                    break;

                case "2":
                    System.out.println("Productos registrados:");
                    for (int i = 0; i < nombres.size(); i++) {
                        System.out.println((i + 1) + ". " + nombres.get(i) + " - $" + precios.get(i) + " x " + cantidades.get(i));
                    }
                    break;

                case "3":
                    double total = 0;
                    for (int i = 0; i < precios.size(); i++) {
                        total += precios.get(i) * cantidades.get(i);
                    }
                    System.out.println("Valor total del inventario: $" + total);
                    break;

                case "4":
                    System.out.println("Gracias por usar el sistema de inventario.");
                    activo = false;
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }
        }

        scanner.close();
    }
}
