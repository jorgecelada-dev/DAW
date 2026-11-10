//Crea un programa que defina un array de 5 elementos con números enteros. Pide al usuario una posición del array y muestra el elemento en esa posición. Usa try-catch para capturar la excepción ArrayIndexOutOfBoundsException si el usuario introduce un índice inválido.


package Ejercicios_Excepciones;

import java.util.Scanner;

public class Ejercicio2_Excepciones {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


    int[] numeros = {1,3,4,5,6};
    int posicion = 0;

        System.out.println("numeros");
    try{
            System.out.println("Escribe la posicion del elemento");
            posicion = teclado.nextInt();
        System.out.println("Elemento en posicion " + posicion + ": " + numeros[posicion]);





        }catch (ArrayIndexOutOfBoundsException e){
        System.out.println("La posicion " + posicion + " no esta comprendida");

    }





    }
}
