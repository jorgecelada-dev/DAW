package Ejerciciosclase_Mix;

import java.util.Scanner;

public class Ejercicio_Basenumerica {
    public static void main(String[] args) {
        Scanner teclado= new Scanner (System.in);

        System.out.println("Escribe el numero en base decimal que quieres traducir");
        int numero = teclado.nextInt();
        int[] bases = {2,8,16};

            for (int i =  0; i < bases.length;i++){
                int base = bases[i];
                int numero_uso = numero;          // asi numero_uso trabaja sobre el valor manteniendo el dato y pudiendo enseñarlo enconsola
                String resultado = "";



                while (numero_uso>0) {
                    int resto = numero_uso % base;
                    char cifra =Character.toUpperCase(Character.forDigit(resto,base));
                    resultado = cifra + resultado;
                    numero_uso = numero_uso/ base;

                }
                System.out.println("Base " + base + "= " + resultado);
            }
            teclado.close();

        }





    }

