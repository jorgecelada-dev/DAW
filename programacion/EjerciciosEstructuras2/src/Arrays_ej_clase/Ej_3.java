package Arrays_ej_clase;

import java.util.Scanner;

public class Ej_3 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        int[] numeros = new int[5];
        System.out.println("Escribe 5 numeros enteros");


        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = teclado.nextInt();


        }
        teclado.close();



        System.out.println("en orden:");
        for (int j = 0; j < numeros.length; j++) {
            System.out.print(numeros[j] + "  ");

        }
        System.out.println();

        System.out.println("al reves:");
        for (int k = numeros.length-1; k >= 0; k--) {
            System.out.print(numeros[k] + "  ");

        }




    }
}