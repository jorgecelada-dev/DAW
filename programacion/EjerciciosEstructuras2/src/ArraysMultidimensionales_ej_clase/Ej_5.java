package ArraysMultidimensionales_ej_clase;

import java.util.Scanner;

public class Ej_5 {
    static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        System.out.println("Introduce la longitud del array");
        int longitud = teclado.nextInt();  //longitud del array
        int[] elemento= new int[longitud];  //array de enteros elegidos


        for (int i = 0; i < elemento.length; i++) {     //numeros por consola

            System.out.println("Introduce el elemento " + (i + 1));
            elemento[i] = teclado.nextInt();

        }

        System.out.print("Array original: ");  //array original print
        for (int p = 0; p < elemento.length; p++) {
            System.out.print(elemento[p] + " ");
        }

        System.out.println();
        System.out.print("Incrementar en 1 los valores pares y en -1 los impares: ");   //Incrementar en 1 los valores pares y en -1 los impares

        for (int j = 0; j < elemento.length; j++) {
            if(elemento[j]%2 == 0){
                elemento[j]++;
            }else if (elemento[j]%2 != 0){
                elemento[j]--;



            }
            System.out.print(elemento[j]+ " ");
        }

        System.out.println();
        System.out.print("Duplicar los valores positivos menores que 5: ");  // Duplicar los valores positivos menores que 5

        for (int k = 0; k < elemento.length; k++) {

            if (elemento[k]<5 && elemento[k] >0 ){
                elemento[k] = elemento[k]*2;
            }
            System.out.print(elemento[k]+ " ");
        }

        System.out.println();
        System.out.print("Sumar a cada valor un valor entero aleatorio entre -5 y 5: "); //Sumar a cada valor un valor entero aleatorio entre -5 y 5

        for (int k = 0; k < elemento.length; k++) {
            elemento[k] = elemento[k] + (int)(Math.random()*5+1);
            System.out.print(elemento[k] + " ");
        }

        System.out.println();
        System.out.print("Mover los datos una posición hacia la derecha: ");
                                                  //   2 - 3 - 4 elemento[elemento.length - 1 = elemento[2] es 4 // pos 0 1 2 (elemento.length - 1) = posicion ultima casilla es 2 //- 4 - 2 - 3
        int aux = elemento[elemento.length - 1];  //  aux = 2
        for (int n = elemento.length - 1; n > 0; n--) {  //Mover los datos una posición hacia la derecha (el primero pasa al segundo, el segundo al tercero, ..., y el último al primero)

            elemento[n] = elemento[n-1];  //0->1, 1->2, 2->3, 3->4, 4->5, 5->vacio, vacio=5 ->0

        }
        elemento[0] = aux;

        for (int s = 0; s < elemento.length; s++) {
            System.out.print(elemento[s] + " ");

        }

        System.out.println();
        System.out.print("Mover los datos una posición hacia la izquierda: ");
        //   2 - 3 - 4 elemento[elemento.length + 1 = elemento[2] es 4 // pos 0 1 2 (elemento.length + 1) = posicion ultima casilla es 2 //- 4 - 2 - 3
        int aux2 = elemento[0];  //  guardo el valor de la 1º casillaº

        for (int n = 0; n < elemento.length-1; n++) {  //paro en la penultima, n+1

            elemento[n] = elemento[n+1];  //0->1, 1->2, 2->3, 3->4, 4->5, 5->vacio, vacio=5 ->0

        }
        elemento[elemento.length-1] = aux2;

        for (int s = 0; s < elemento.length; s++) {
            System.out.print(elemento[s] + " ");
        }



    }
}
