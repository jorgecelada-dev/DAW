//Crea un programa con un array de 7 números.
// Pide al usuario un número a buscar y usa un bucle for
// para recorrer el array. Si el número existe, muestra su posición.
// Si no existe, indica que no se encontró.

package Ejercicios_arrays_unidimensionales;

import java.util.Scanner;

public class Ejercicio4_Arrays {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        int[] numero = {12,45,46,78,65,22,13};
        int intento =0;

        for(int i = 0; i<7; i++){
            System.out.println("Busca un numero!");
            intento = teclado.nextInt();

            if (intento == numero[i]){
                System.out.println("numero encontrado, posicion: " + (i+1));
            }else if(intento != numero[i]){
                System.out.println("numero no encontrado");
            }



        }


    }
}
