//Escribe un programa que cree un array de 7 números.
// Usa un bucle for para crear un nuevo array con los elementos en orden inverso.
// Muestra ambos arrays: el original y el invertido.


package Ejercicios_arrays_unidimensionales;

import java.util.Arrays;

public class Ejercicio9_Arrays {
    public static void main(String[] args) {
        int[] numeros = {1,2,3,4,5,6,7};    //posiciones 0 1 2 3 4 5 6
        int[] numerosInvertidos = new int[numeros.length];

        System.out.println("Array: " + Arrays.toString(numeros));


        for(int i= 0; i<numeros.length; i++){

            numerosInvertidos[i]  =   numeros[numeros.length-1-i];    // posicion 0 = 7 -1 -0= 6, posicion 1= 7-1-1= 5, posicion 2 = 7-1-2 =4
            // CASILLA O 1 2...           CASILLA 7  6  5...
        }
        System.out.println("Array invertido: " + Arrays.toString(numerosInvertidos));

    }
}
