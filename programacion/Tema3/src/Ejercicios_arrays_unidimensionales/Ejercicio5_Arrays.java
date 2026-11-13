//Escribe un programa que defina un array de 10 números enteros.
// Usa un bucle for para contar cuántos números son mayores que 50
// y muestra el resultado.

package Ejercicios_arrays_unidimensionales;

import java.util.Arrays;

public class Ejercicio5_Arrays {
    public static void main(String[] args) {
        int[] numeros = {2,4,60,8,10,120,14,160,18,200};
        int mayores=0;
        for(int i=0; i<10; i++){
            if (numeros[i] > 50){
                mayores++;
            }

        }
        System.out.println("Array: " + Arrays.toString(numeros));
        System.out.println("Numeros mayores que 50: " + mayores);
    }
}
