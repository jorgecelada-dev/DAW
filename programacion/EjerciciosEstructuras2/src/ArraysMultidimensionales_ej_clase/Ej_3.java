package ArraysMultidimensionales_ej_clase;

import java.util.Scanner;

public class Ej_3 {
    static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce la 1ª cantidad de numeros a introducir");
        int longitud1 = teclado.nextInt();  //longitud del array
        System.out.println("Introduce la 2ª cantidad de numeros a introducir");
        int longitud2 = teclado.nextInt();

        int longitudMayor = longitud1;

        if(longitudMayor <=longitud2){
            longitudMayor = longitud2;
        }



        int[] valores1= new int[longitudMayor];  //array de enteros 1
        System.out.println("Rellenando el primer array con numeros ramndom");
        for (int i = 0; i < valores1.length; i++) {
            valores1[i] = (int)(Math.random()*100);
            System.out.println("Array " + (i+1) + ": " + valores1[i] );
        }


        int[] valores2= new int[longitudMayor];   //array de enteros 2
        System.out.println("Rellenando el segundo array con numeros ramndom");
        for (int j = 0; j < valores2.length; j++) {
            valores2[j] = (int)(Math.random()*100);
            System.out.println("Posicion Array " + (j+1) + ": " + valores2[j] );

        }
        int[] valores3= new int[longitudMayor];
        System.out.println("Rellenando el tercer array sumando ambos");   //array de enteros 3
        for (int k = 0; k < valores3.length; k++) {
            valores3[k] = valores1[k] + valores2[k];
            System.out.println("Posicion Array " + (k+1) + ": " + valores3[k] );

        }


    }
}
