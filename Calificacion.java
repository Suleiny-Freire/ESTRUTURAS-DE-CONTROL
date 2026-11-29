package com.suleinyfreire.calificacion;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class Calificacion {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar la calificacion.
        Scanner sc = new Scanner(System.in);

        // Solicito una calificacion entre 0 y 10.
        System.out.println("Ingrese una calificacion entre 0 y 10");
        double calificacion = sc.nextDouble();

        // Verifico que la calificacion este dentro del rango.
        if (calificacion < 0 || calificacion > 10) {

            System.out.println("Calificacion no valida");

        // Verifico si la calificacion está entre 9 y 10.
        } else if (calificacion >= 9) {

            System.out.println("Excelente");

        // Verifico si la calificacion esta entre 8 y 8.99.
        } else if (calificacion >= 8) {

            System.out.println("Muy Bueno");

        // Verifico si la calificacion esta entre 7 y 7.99.
        } else if (calificacion >= 7) {

            System.out.println("Bueno");

        // Verifico si la calificacion esta entre 5 y 6.99.
        } else if (calificacion >= 5) {

            System.out.println("Regular");

        // Si no cumple las condiciones anteriores, es deficiente.
        } else {

            System.out.println("Deficiente");
        }

    }
}