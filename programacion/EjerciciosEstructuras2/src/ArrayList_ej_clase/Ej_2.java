package ArrayList_ej_clase;

import java.util.ArrayList;

public class Ej_2 {
    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            numeros.add((int)(Math.random()*101)); //rellenar lista con aleatorios
        }

        int minimo = 100000;
        int maximo =0;
        double media = 0;
        int suma = 0;

        System.out.println("numeros: " + numeros);

        for (int i = 0; i < numeros.size(); i++) {

            suma = suma + numeros.get(i);//recorrerla
            media = ((double)suma / numeros.size());


            if(numeros.get(i) >= maximo) {
                maximo = numeros.get(i);
            }
             if (numeros.get(i)<= minimo) {
                minimo = numeros.get(i);
            }

        }




        System.out.println("media: " + media);  //mostrar resultados
        System.out.println("suma: " + suma);
        System.out.println("minimo: " + minimo);
        System.out.println("maximo: " + maximo);





    }
}
