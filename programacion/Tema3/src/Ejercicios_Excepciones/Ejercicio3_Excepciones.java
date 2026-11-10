package Ejercicios_Excepciones;

import java.util.Scanner;

public class Ejercicio3_Excepciones {
    public static void main() {
        Scanner teclado = new Scanner(System.in);



        System.out.println("introduce un numero");
        String texto = teclado.nextLine();
        int numero;
        try{
            numero = Integer.parseInt(texto);
            System.out.println("tu numero es: " + numero);


        }catch (NumberFormatException e){

            System.out.println("Este dato no se puede convertir a numero");

        }


    }
}
