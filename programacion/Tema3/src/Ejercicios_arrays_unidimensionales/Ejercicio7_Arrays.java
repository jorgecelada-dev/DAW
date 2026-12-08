package Ejercicios_arrays_unidimensionales;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;

public class Ejercicio7_Arrays {
    public static void main(String[] args) {


    int[] numeros = {15,8,23,4,19,12};
    int mayor = 0;
    int menor = 10000;

    for(int i=0; i< numeros.length; i++){
        if (numeros[i]>mayor){
            mayor = numeros[i];
        }
        if (numeros[i]<menor){
            menor = numeros[i];
        }
    }
        System.out.println("Array: " + Arrays.toString(numeros));
    System.out.println("El numero mayor es: " + mayor);
    System.out.println("El numero menor es: " + menor);


    }

}
