package com.suleinyfreire.solicitudclave;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class SolicitudClave {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar la contraseña.
        Scanner sc = new Scanner(System.in);

        // Guardo la contraseña correcta.
        String contrasenaCorrecta = "java2026";
        String claveIngresada;

        // Solicito la contraseña hasta que sea correcta.
        do {
            System.out.println("Ingrese la clave:");
            claveIngresada = sc.nextLine();

            // Verifico si la contraseña es incorrecta.
            if (!claveIngresada.equals(contrasenaCorrecta)) {
                System.out.println("Clave incorrecta");
            }

        } while (!claveIngresada.equals(contrasenaCorrecta));

        // Muestro el mensaje si la contraseña es correcta.
        System.out.println("Acceso concedido");
    }
}
