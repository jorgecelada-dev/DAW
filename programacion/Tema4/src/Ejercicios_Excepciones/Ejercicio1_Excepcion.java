package Ejercicios_Excepciones;

import java.util.Scanner;

public class Ejercicio1_Excepcion {
    public static void main(String[] args) {
        Scanner teclado= new Scanner(System.in);
        System.out.println("Escribe un numero");
        int numero1 = teclado.nextInt();
        System.out.println("Escribe otro numero para dividir");
        int numero2 = teclado.nextInt();
        try{
            double division = numero1/numero2;



        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero");

        }

    }
}
