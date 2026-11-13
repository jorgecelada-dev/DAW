package Ejercicios_arrays_unidimensionales;

import java.util.Arrays;

public class Ejercicio6_Arrays {
    public static void main() {
        double[] numeros = {4.5,7.2,3.8,9.1,5.6,8.3,6.7,4.9};
        double suma =0;
        for(int i=0; i<8; i++){
            suma = suma + numeros[i];


        }
        System.out.println("Array: " + Arrays.toString(numeros));
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + suma/8);  //¿como puedo en vez de poner 8 poner el numerode casillas del array?
    }
}
