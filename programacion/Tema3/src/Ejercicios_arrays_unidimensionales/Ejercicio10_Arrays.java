//Desarrolla un programa que pida al usuario cuántos estudiantes hay en una clase.
// Crea un array para almacenar sus calificaciones (0-10).
// Usa un bucle while para rellenar el array con las notas. Luego, usa un bucle for para:
//
//1. Mostrar todas las calificaciones
//2. Calcular el promedio de la clase
//3. Contar cuántos estudiantes aprobaron (nota ≥ 5)
//4. Encontrar la nota más alta y la más baja
//
//Ejemplo de salida por consola:

package Ejercicios_arrays_unidimensionales;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio10_Arrays {
    public static void main(String[] args) {
        try(Scanner teclado = new Scanner(System.in)){   //para repasar excepciones simplemente,usando el teclado.close



        System.out.println("cuantos estudiantes hay en tu clase?");
        int alumnosN = teclado.nextInt();  // alumnos =10

        double [] calificacion = new double[alumnosN];  //0,1,2,3,4,5,6,7,8,9


        int aprobados= 0;
        double suma = 0;
        double max = 0;
        double min = 99;

        int i = 0;
        while (i < alumnosN){
            System.out.println("Introduce la calificacion del alumno " + (i+1) + ": ");
            calificacion[i]= teclado.nextDouble();
            i++;     //debe ir al final para que empiece rellenando la casilla 0 del array


        }



        System.out.println("--REPORTE DE CALIFICACIONES--");
        System.out.println("Calificaciones: " + Arrays.toString(calificacion));

        for(int j =0; j<alumnosN; j++){

            System.out.println("Alumno " + (j+1) + ": " + calificacion[j]);

            suma = suma + calificacion[j];

            if (calificacion[j]>=5){
                aprobados++;
            }
            if (calificacion[j]>max){
                max = calificacion[j];
            }
            if (calificacion[j]<min){
                min = calificacion[j];
            }

        }
        System.out.println("Media de calificaciones: " + suma/alumnosN);
        System.out.println("Estudiantes aprobados: " + aprobados);
        System.out.println("Nota mas alta: " + max);
        System.out.println("nota mas baja: " + min);

        }catch (Exception e){
            System.out.println("Error al cerrar");
        }

        }

    }

