// este me ha costado mas que el resto, por el concepto de array

package Ejercicios_While_DoWhile;

import java.util.Scanner;

public class Ejercicio9_While {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("¿cuantos estudiantes hay?");
        int cantidad = teclado.nextInt();

        int contador = 0;    // donde empieza el contador, en 0
        int [] calificacion = new int [cantidad] ;   //array, donde guarda los valores de las calificaciones de 0 a cantidad

        while(contador<cantidad){     // la condicion hasta donde hay que ejecutar el while
            contador++;              // contador avanza 1 en cada vuelta

            System.out.println("introduce la nota del estudiante " + contador + " (0-10) " );
            calificacion[contador-1] = teclado.nextInt();  // resta 1 por que el array calificacion empieza en 0 y el contador en 1
        }

        System.out.println("----REPORTE DE CALIFICACIONES----");

        for (int i = 0 ; i < cantidad; i++){            //fallaba mucho por que ponia i <=cantidad, que hace que guarde un valor en una casilla que no existe
            String nota;

            switch(calificacion[i]){
                case 0, 1, 2:
                    nota = "F";
                    break;
                case 3, 4:
                    nota = "D";
                    break;
                case 5, 6:
                    nota = "C";
                    break;
                case 7, 8:
                    nota = "B";
                    break;
                case 9, 10:
                    nota = "A";
                    break;
                default:
                    nota= "nota no valida";

            } System.out.println("Estudiante " + (i+1) + ":  " + calificacion[i] + " puntos = Nota " + nota );




        }




    }
}
