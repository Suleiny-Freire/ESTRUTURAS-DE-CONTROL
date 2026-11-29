package com.suleinyfreire.operacionesbasicas;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class OperacionesBasicas {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Solicito el primer numero entero.
        System.out.println("Ingrese el primer numero entero:");
        int numero1 = sc.nextInt();

        // Solicito el segundo numero entero.
        System.out.println("Ingrese el segundo numero entero:");
        int numero2 = sc.nextInt();

        // Realizo las operaciones con los dos numeros.
        int suma = numero1 + numero2;
        int resta = numero1 - numero2;
        int multiplicacion = numero1 * numero2;
        double division = (double) numero1 / numero2;
        int residuo = numero1 % numero2;

        // Muestro los resultados de las operaciones.
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);
        System.out.println("Residuo: " + residuo);
    }
}