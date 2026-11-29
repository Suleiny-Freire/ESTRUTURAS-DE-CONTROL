package com.suleinyfreire.solicitudnumerospositivos;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class SolicitudNumerosPositivos {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Inicializo las variables.
        int numero;
        int cantidad = 0;
        int suma = 0;

        // Solicito numeros hasta ingresar uno negativo.
        do {
            System.out.println("Ingrese un numero positivo:");
            numero = sc.nextInt();

            // Cuento y sumo si el numero no es negativo.
            if (numero >= 0) {
                cantidad++;
                suma = suma + numero;
            }

        } while (numero >= 0);

        // Muestro la cantidad y la suma total.
        System.out.println("Cantidad de numeros ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
    }
}