/*Pedir 10 sueldos por consola y  mostrar su suma, media y cuantos hay mayores de 1000€. */

package Ejerciciosclase_Mix;

import java.util.Scanner;

public class Ejercicio_sueldos {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n = 0;
        double sumatotal = 0;
        int i;

        for (i = 0; i<3; i++){
            System.out.println("Escribe tu sueldo mensual");
            double sueldo =teclado.nextDouble();
            sumatotal = sumatotal + sueldo;
            if (sueldo>1000){
                n++;
            }


        }
        System.out.printf("Suma total de sueldos: %.2f $\n" ,sumatotal);
        System.out.printf("Media de sueldos: %.2f $\n" , sumatotal/i );
        System.out.println("Sueldos mayores de 1000: "+ n);

    }
}
