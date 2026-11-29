package com.suleinyfreire.solicitudnotas;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class SolicitudNotas {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar la nota.
        Scanner sc = new Scanner(System.in);

        // Solicito la nota del estudiante.
        System.out.println("Ingrese la nota del estudiante:");
        double nota = sc.nextDouble();

        // Verifico si la nota es mayor o igual a 7.
        if (nota >= 7) {

            // Muestro este mensaje si cumple la condición.
            System.out.println("Aprobado");

        } else {

            // Muestro este mensaje si no cumple la condición.
            System.out.println("Reprobado");
        }
    }
}
