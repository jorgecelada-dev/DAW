/*    Parte 2: Modifica el ejercicio anterior para que una vez adivinado
    el número el sistema muestre el siguiente mensaje: "Quieres volver a jugar (S/N)":

            - En caso de introducir N la aplicación se detendrá
- En caso de introducir S la aplicación empezará de nuevo (generando un aleatorio, pidiendo números hasta acertar el generado, etc...) Cuando el usuario acierte el número generado se mostrará un mensaje diciendo si ha superado el record de intentos (si ha hecho menos intentos que las veces anteriores) (AdivinaRecord)
            */

package Ejerciciosclase_Mix;

import java.util.Scanner;

public class Ejercicio_Adivinacion2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String decision;
        int record = 1000;

        do {
            int aleatorio = (int) (Math.random() * 21);         /* math.radom devuelve un double y esta entre 0 y 1, por lo que hay que multiplicarlo x10 y cger el primer digitp haciendo un casting a int
        cuidado, en este caso no esta cogiendo el 20, para eso * 20 +1*/
         System.out.println("Numero secreto rendom -> " + aleatorio);
            int intentos = 0;
            int numero;

            do {

                System.out.println("Introduce tu intento");
                numero = teclado.nextInt();
                intentos++;
                if (numero != aleatorio) {
                    System.out.println("lo siento intentalo de nuevo");

                } else if (numero == aleatorio) {
                    System.out.println("Enhorabuena! numero correcto");

                }



            } while (numero != aleatorio);


            System.out.println("Numero de intentos: " + intentos);
            if (record > intentos){
                record = intentos;
                System.out.println("Has superado el record!");
                System.out.println("Tu partda: " + intentos);
                System.out.println("Record actual es: " + record);
            }else if (record < intentos){

                System.out.println("No has superado el record");
                System.out.println("Record actual es: " + record);
                System.out.println("Tu partida: " + intentos);
            }else if(intentos == record){
                System.out.println("Has igualado el record");

            }
            System.out.println("¿Quieres volver a jugar?      SI -> (S)       NO -> (N)");
            decision = teclado.next();

        } while (decision.equalsIgnoreCase("S"));

        System.out.println("cerrando la partida");
    }

}




