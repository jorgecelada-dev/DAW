//Crea un programa con un array de 10 palabras (pueden repetirse).
// Pide al usuario una palabra y usa un bucle for para contar
// cuántas veces aparece esa palabra en el array.
package Ejercicios_arrays_unidimensionales;

import java.util.Scanner;

public class Ejercicio8_Arrays {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String[] mascotas = {"gato", "perro", "cabra", "pajaro", "pez", "perro", "gato", "gato", "pez","mosca"};

        System.out.println("Busca un animal:");
        String adivinacion= teclado.nextLine();


        int repetido =0;


        for (int i=0; i< mascotas.length; i++){
            if(adivinacion.equals(mascotas[i])){
                repetido++;


            }
            }
        if(repetido>0){
            System.out.println("Animal encontrado");
            System.out.println("numero de veces repetido: " + repetido);
        }else {
            System.out.println("Animal no encontrado");
        }



    }
}

