//Desarrolla un programa que cree un array vacío de tamaño 5.
// Usa un bucle for para pedir al usuario que introduzca 5 nombres, guardándolos en el array.
// Al final, muestra todos los nombres almacenados

package Ejercicios_arrays_unidimensionales;

import java.util.Scanner;

public class Ejercicio3_Arrays {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] nombre = new String[5];                 // cuando sabemos el tamaño pero lo queremos con casillas vacias

        for(int i = 0; i<5; i++){
            System.out.println("Introduce el nombre " + (i+1));  //por el cero
            nombre[i] = teclado.nextLine();
        }

        System.out.println("Nombres introducidos: ");
        System.out.println(nombre[0]);
        System.out.println(nombre[1]);
        System.out.println(nombre[2]);
        System.out.println(nombre[3]);
        System.out.println(nombre[4]);

    }
}
