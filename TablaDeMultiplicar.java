package com.suleinyfreire.tablademultiplicar;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class TablaDeMultiplicar {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar el numero.
        Scanner sc = new Scanner(System.in);

        // Solicito el numero de la tabla.
        System.out.println("Ingrese un numero entero:");
        int numero = sc.nextInt();

        // Muestro la tabla desde el 1 hasta el 12.
        for (int i = 1; i <= 12; i++) {

            // Multiplico el numero por el valor de i.
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }
}