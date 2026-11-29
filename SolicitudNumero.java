package com.suleinyfreire.solicitudnumero;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class SolicitudNumero {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar el número.
        Scanner sc = new Scanner(System.in);

        // Solicito un número entre 1 y 7.
        System.out.println("Ingrese un numero entre 1 y 7:");
        int numero = sc.nextInt();

        // Muestro el día correspondiente al número usando la estrutura Switch.
        switch (numero) {

            case 1:
                System.out.println("Lunes");
                break;

            case 2:
                System.out.println("Martes");
                break;

            case 3:
                System.out.println("Miercoles");
                break;

            case 4:
                System.out.println("Jueves");
                break;

            case 5:
                System.out.println("Viernes");
                break;

            case 6:
                System.out.println("Ssbado");
                break;

            case 7:
                System.out.println("Domingo");
                break;

            default:
                // Muestro este mensaje si el número no está entre 1 y 7.
                System.out.println("Numero no valido");
                break;
        }
    }
}