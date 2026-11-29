package com.suleinyfreire.solicitudedad;


import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class SolicitudEdad {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar la edad por teclado.
        Scanner sc = new Scanner(System.in);

        // Solicito la edad de la persona.
        System.out.println("Ingrese la edad:");

        // Guardo la edad ingresada en una variable.
        int edad = sc.nextInt();

        // Compruebo si la edad es mayor o igual a 18.
        if (edad >= 18) {

            // Muestro el mensaje si la persona es mayor de edad.
            System.out.print("Es mayor de edad.");
        }
    }
}

