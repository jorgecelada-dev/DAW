package ArrayList_ej_clase;

import java.util.ArrayList;
import java.util.Scanner;

public class Ej_1 {
    static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<String> palabras = new ArrayList<>();


        System.out.println("Escribe 5 palabras");
        for (int i = 0; i < 5; i++) {
            palabras.add(teclado.nextLine());
        }
        System.out.println(palabras);
    }
}
