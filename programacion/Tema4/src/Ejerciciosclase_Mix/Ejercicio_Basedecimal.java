package Ejerciciosclase_Mix;

import java.util.Scanner;

public class Ejercicio_Basedecimal {
    public static void main(String[] args) {
        Scanner teclado= new Scanner (System.in);

        System.out.println("Escribe el numero que quieres traducir");
        String numero = teclado.next();

        System.out.println("Escribe la base sobre la que quierees operar  2, 8 o 16");
        int base = teclado.nextInt();
        if (base !=2 && base !=8 && base !=16){
            System.out.println("base incorrecta");

        } else  {
            int resultado= 0;

            for (int i =  0; i < numero.length();i++){
                char cifra = numero.charAt(i);
                int valor = Character.digit(cifra, base);
                int posicion = numero.length() - 1- i;         //las potencias se cuentan por la derecha por seo no es int posiion = 1
                resultado = resultado + valor* (int)Math.pow(base, posicion);

            } System.out.println("resultado en base " + base + "= " + resultado);

        }





    }
}
