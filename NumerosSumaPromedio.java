package com.suleinyfreire.numerossumapromedio;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class NumerosSumaPromedio {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Inicializo la variable para guardar la suma.
        int suma = 0;

        // Solicito los 10 numeros enteros.
        for (int i = 1; i <= 10; i++) {

            System.out.println("Ingrese el numero " + i + ":");
            int numero = sc.nextInt();

            // Acumulo cada numero en la suma.
            suma = suma + numero;
        }

        // Calculo el promedio de los 10 numeros.
        double promedio = (double) suma / 10;

        // Muestro la suma y el promedio.
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}