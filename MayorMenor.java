package com.suleinyfreire.mayormenor;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class MayorMenor {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Solicito el primer numero.
        System.out.println("Ingrese el numero 1:");
        int numero = sc.nextInt();

        // Inicializo el mayor y el menor.
        int mayor = numero;
        int menor = numero;

        // Solicito los nueve numeros restantes.
        for (int i = 2; i <= 10; i++) {

            System.out.println("Ingrese el numero " + i + ":");
            numero = sc.nextInt();

            // Verifico si el numero es el nuevo mayor.
            if (numero > mayor) {
                mayor = numero;
            }

            // Verifico si el numero es el nuevo menor.
            if (numero < menor) {
                menor = numero;
            }
        }

        // Muestro el numero mayor y el numero menor.
        System.out.println("Numero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);
    }
}