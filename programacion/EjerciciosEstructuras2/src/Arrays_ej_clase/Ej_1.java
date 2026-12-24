package Arrays_ej_clase;

import java.util.Scanner;

public class Ej_1 {


    public static void main (String[] args){
        Scanner teclado= new Scanner(System.in);


        int[] numeros = new int[10];
        System.out.println("Escribe 10 numeros enteros");



        for (int i = 0; i < 10; i++) {

            numeros[i] = teclado.nextInt();
        }


        teclado.close();


        for (int j = 0; j <=9; j++) {

            System.out.println( j + " " + numeros[j]);
        }









    }
}
