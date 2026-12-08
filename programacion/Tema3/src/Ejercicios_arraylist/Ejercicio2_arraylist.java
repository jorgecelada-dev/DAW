package Ejercicios_arraylist;

import java.util.Scanner;
import java.util.ArrayList;

public class Ejercicio2_arraylist {
    public static void main (String[] args) {


        Scanner teclado = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();


        for (int i = 0; i < 5; i++) {
            System.out.println("Introduce el numero " + (i + 1) + ": ");
            numeros.add(teclado.nextInt());
        }

        System.out.println("Numeros: " + numeros);
        int suma = 0;

        for (int i = 0; i < numeros.size(); i++) {
            suma = suma + numeros.get(i);

        }

        System.out.println("Suma: " + suma);

        int mayor = numeros.getFirst();

        for (int i = 0; i < numeros.size(); i++) {
            if(numeros.get(i)> mayor){
                mayor = numeros.get(i);
            }

        }
        System.out.println("Numero mayor es: " + mayor);

        System.out.println("Escribe un numero para buscarlo en la lista:");
        int numeroIntroducido = teclado.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < numeros.size(); i++) {
            if(numeroIntroducido == numeros.get(i)){
                encontrado = true;
            }
        }

        if (encontrado ==true){
            System.out.println("El numero introducido está en la lista");
        }else System.out.println("El numero introducido no está en la lista");







    }

    }

