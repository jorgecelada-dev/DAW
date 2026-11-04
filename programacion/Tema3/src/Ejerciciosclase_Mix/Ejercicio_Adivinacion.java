/*Crea un programa que genere un número aleatorio (entre 0 y 20) de entrada y lo guarde en una variable.
 El sistema irá pidiendo números al usuario hasta que coincida con el aleatorio generado
 (en caso de no coincidir mostrará el mensaje "Lo siento, intentalo de nuevo").
 Cuando coincida el sistema deberá mostar el mensaje "Enhorabuena, has acertado el número en 5 intentos" (Adivina)

Parte 2: Modifica el ejercicio anterior para que una vez adivinado
 el número el sistema muestre el siguiente mensaje: "Quieres volver a jugar (S/N)":

- En caso de introducir N la aplicación se detendrá
- En caso de introducir S la aplicación empezará de nuevo (generando un aleatorio, pidiendo números hasta acertar el generado, etc...) Cuando el usuario acierte el número generado se mostrará un mensaje diciendo si ha superado el record de intentos (si ha hecho menos intentos que las veces anteriores) (AdivinaRecord)
*/
package Ejerciciosclase_Mix;
import java.util.Scanner;
public class Ejercicio_Adivinacion {
    public static void main(String[] args){


        Scanner teclado = new Scanner(System.in);
        int aleatorio = (int) (Math.random() * 20 + 1 );         /* math.radom devuelve un double y esta entre 0 y 1, por lo que hay que multiplicarlo x10 y cger el primer digitp haciendo un casting a int
        cuidado, en este caso no esta cogiendo el 20, para eso * 20 +1
         /*System.out.println("numero secreto rendom -> " + aleatorio);*/
        int intentos = 0;
        int numero;
        do  {

            System.out.println("Introduce tu intento");
            numero = teclado.nextInt();
            intentos++;
            if (numero != aleatorio) {
                System.out.println("lo siento intentalo de nuevo");

            }

            if (numero == aleatorio) {
                System.out.println("enhorabuena! numero correcto");
            }




            } while(numero != aleatorio);

            System.out.println("numero de intentos: " + intentos);
        }
}
