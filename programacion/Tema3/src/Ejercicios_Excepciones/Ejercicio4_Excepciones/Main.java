package Ejercicios_Excepciones.Ejercicio4_Excepciones;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        System.out.println("introduce tu edad ");
        int edad = teclado.nextInt();


        try {
            ValidarEdad(edad);
            System.out.println("Edad valida " + edad + " años");
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());


        }

    }

    public static void ValidarEdad(int edad) throws EdadInvalidaException {

        if (edad < 0) {
            throw new EdadInvalidaException("La edad no puede ser negativa");
        } else if (edad > 120) {
            throw new EdadInvalidaException("La edad no puede ser mayor de 150");
        }


    }
}


