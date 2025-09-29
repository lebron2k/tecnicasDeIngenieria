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
public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        double saldo=0;
        boolean bucle=true;
        while (bucle)
        {
            System.out.println("Banco LBJ\n\n1. Mostrar saldo\n2. Depositar\n3. Retirar\n4. Salir\nPresione un numero: ");
            String menu=scanner.next();
            switch(menu)
            {
                case "1":
                    System.out.println("Su saldo es: $"+saldo);
                    break;
                case "2":
                    try {System.out.println("Ingrese saldo a depositar: ");
                    double deposito= scanner.nextDouble();
                    if (deposito>0)
                    {
                    saldo +=deposito;
                        System.out.println("Se ha depositado exitosamente $"+deposito+" en su cuenta!");}
                    else{System.out.println("Ingrese un numero positivo");}
                        
                    } catch (Exception e) {
                        System.out.println("Ingrese un numero valido");
                    }
                    break;
                case "3":
                    try {
                        System.out.println("Ingrese monto a retirar");
                        double retiro=scanner.nextDouble();
                        if(retiro<saldo)
                        {saldo=saldo-retiro;
                            System.out.println("Se ha retirado $"+retiro+" existosamente de su cuenta");}
                        else{System.out.println("Fondos Insuficientes");}
                    } catch (Exception e) {
                        System.out.println("Ingrese un numero valido");
                    }
                    break;
                case "4":
                    System.out.println("Gracias por utilizar la banca en linea");
                    bucle=false;
                    break;
                    
                    
            }
        }
    }
}
