package ArraysMultidimensionales_ej_clase;

import java.util.Scanner;

public class Ej_1 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        int[] valores= new int[5];
        int suma= 0 ;


        System.out.println("introduce 5 valores");
        for (int i = 0; i < valores.length; i++) {
            valores[i] = teclado.nextInt();
            suma = valores[i] + suma;
            valores[i]= valores[i]*2;

        }
        System.out.println("valores: ");
        for (int j = 0; j < valores.length; j++) {
            System.out.print(valores[j]);
            System.out.print(" ");
        }

        System.out.println();
        int media= suma/valores.length;

        System.out.println("suma: " + suma);
        System.out.println("media: " + media);



    }

}
