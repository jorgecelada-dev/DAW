package Arrays_ej_clase;

import java.util.Arrays;

public class Ej_2 {

    public static void main(String[] args) {

        System.out.println("Generando numeros aleatorios...");


        int [] lista = new int[30];
        double suma =0;
        double media =0;


        for (int i = 0; i < lista.length; i++) {
            int numero = (int)(Math.random()*11);
            System.out.println(i + "->" + numero);
            lista[i] = numero ;
            suma = suma + numero;

        }

        media = suma/lista.length;

        System.out.println("Puntos totales: " + suma);
        System.out.println("media de puntos: " + media);






    }
}