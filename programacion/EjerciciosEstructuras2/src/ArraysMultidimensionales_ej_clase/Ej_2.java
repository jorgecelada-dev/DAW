package ArraysMultidimensionales_ej_clase;

import java.util.Scanner;

public class Ej_2 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce la cantidad de numeros a introducir");
        int longitud = teclado.nextInt();  //longitud del array
        int[] valores= new int[longitud];  //array de enteros
        int suma= 0 ;
        int numeroMayor=0;
        int numeroMenor=10000000;



        for (int i = 0; i < valores.length; i++){
            System.out.println("introduce el valor " + (i+1));  //pide al usuario introducirdatos del array
            valores[i] = teclado.nextInt();
            suma = suma + valores[i];;

            if(valores[i] >= numeroMayor){                //elemento mayr y menor
                numeroMayor = valores[i];
            }
            if(valores[i] <= numeroMenor){
                numeroMenor = valores[i];
            }


        }
        System.out.println("valores: ");  //saca por plantlla los valores
        for (int j = 0; j < valores.length; j++) {
            System.out.print(valores[j]);
            System.out.print(" ");
        }

        System.out.println(); // saca la suma
        double media = suma/valores.length;  //media




        System.out.println("suma: " + suma);
        System.out.println("media: " + media);
        System.out.println("Numero Mayor: " + numeroMayor);
        System.out.println("Numero Menor: " + numeroMenor);



    }




}

