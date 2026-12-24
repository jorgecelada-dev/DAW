package Arrays_ej_clase;

import java.util.Scanner;

public class Ej_07 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);


        String[] palabras = new String[5];
        String palabraAzar;
        int numeroLetrasTotal = 0;
        int mediaLetras = 0;
        String palabraConMasLetras = "";
        String palabraConMenosLetras = "                                     ";
        int opcion;

        System.out.println("Escribe 5 palabras");



        for (int i = 0; i <= palabras.length-1; i++) {
            palabras[i] = teclado.next();

            numeroLetrasTotal = palabras[i].length() + numeroLetrasTotal;


            if( palabras[i].length() >= palabraConMasLetras.length()){
                palabraConMasLetras = palabras[i];
            }

            if( palabras[i].length() <= palabraConMenosLetras.length()){
                palabraConMenosLetras = palabras[i];
            }


        }

        mediaLetras =numeroLetrasTotal/ palabras.length;

do {
    System.out.println("Menu de opciones");
    System.out.println(" ");

    System.out.println("1. Ver todos las palabras");
    System.out.println("2. Obtener una plabara al azar");
    System.out.println("3. Ver número total de letras entre todas las palabras");
    System.out.println("4. Ver media de letras");
    System.out.println("5. Ver palabra con menos letras");
    System.out.println("6. Ver palabra con mas letras");

    System.out.println(" ");
    System.out.println("Elige una opcion");
    opcion = teclado.nextInt();

    switch (opcion){

        case 1:
            System.out.println("Lista de palabras:");
            for (int n = 0; n < palabras.length; n++) {

                System.out.println(palabras[n]);
            }
            break;


        case 2:
            System.out.println("Palabra al azar: ");
            int j = (int)(Math.random()*5+1);
            palabraAzar = palabras[j];

            System.out.println(palabraAzar);
            break;

        case 3:
            System.out.println("Letras totales = " + numeroLetrasTotal);

            break;


        case 4:
            System.out.println("Media de Letras = " + mediaLetras);

            break;

        case 5:
            System.out.println(palabraConMenosLetras);
            break;

        case 6:
            System.out.println(palabraConMasLetras);
            break;

        case 7:

        default:
            System.out.println("dato introducido no válido");
            break;

    }

}while(opcion == 1 || opcion ==2 || opcion ==3 || opcion ==4 || opcion ==5 || opcion ==6);
        System.out.println("programa cerrado");


    }
}
