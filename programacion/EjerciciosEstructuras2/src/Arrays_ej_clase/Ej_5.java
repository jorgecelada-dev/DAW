package Arrays_ej_clase;

import java.util.Scanner;

public class Ej_5 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);


        int[] numeros = new int[5];
        String[] paridad = new String[5];



        System.out.println("Escribe 5 numeros enteros");


        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = teclado.nextInt();


            if ((numeros[i]%2) == 0){
                paridad[i] = "par";

            }else {
                paridad[i] = "impar";

            }
        }

        teclado.close();

        for (int t = 0; t < numeros.length; t++) {
            System.out.println(numeros[t] + " -> " + paridad[t]);

        }
    }
}

