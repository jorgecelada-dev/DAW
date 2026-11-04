package ejercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int n;
        Contador c1= new Contador();
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduzca el valor para inicializar el contador");
        n=teclado.nextInt();

        c1.setCont(n);

        c1.incrementar();

        System.out.println(c1.getCont());

        c1.incrementar();

        c1.incrementar();

        System.out.println(c1.getCont());  // el valor deberia haber incrementado

        Contador c2 = new Contador(10);

        c2.incrementar();
        System.out.println(c2.getCont());

        c2.decrementar();
        System.out.println(c2.getCont());

        Contador c3 = new Contador(100);
        c3.decrementar();
        System.out.println(c3.getCont());



    }
}
