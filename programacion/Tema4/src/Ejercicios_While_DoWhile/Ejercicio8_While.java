package Ejercicios_While_DoWhile;

import java.util.Scanner;

public class Ejercicio8_While {
    public static void main(String[] args) {
        int edad;

        do{
            Scanner teclado =new Scanner(System.in);
            System.out.println("Escribe tu edad");
            edad = teclado.nextInt();

            if (edad >0 && edad <120){
                System.out.println("Edad valida: " + edad);
                break;


            }else {
                System.out.println("Edad no valida. debe estar entre 0 y 120");
            }


        }while (edad>0);



        }

    }
