package com.suleinyfreire.registroestudiantes;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class RegistroEstudiantes {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los datos.
        Scanner sc = new Scanner(System.in);

        // Solicito el nombre de la persona.
        System.out.println("Ingrese su nombre:");
        String nombre = sc.nextLine();

        // Solicito la edad de la persona.
        System.out.println("Ingrese su edad:");
        int edad = sc.nextInt();
        sc.nextLine();

        // Solicito la carrera de la persona.
        System.out.println("Ingrese su carrera:");
        String carrera = sc.nextLine();

        // Solicito la estatura de la persona.
        System.out.println("Ingrese su estatura:");
        double estatura = sc.nextDouble();

        // Muestro todos los datos ingresados.
        System.out.println("===== PERFIL DE LA PERSONA =====");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura);
        System.out.println("=====================================");
    }
}
