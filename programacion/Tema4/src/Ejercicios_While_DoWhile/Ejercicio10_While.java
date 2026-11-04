package Ejercicios_While_DoWhile;


import java.util.Scanner;

public class Ejercicio10_While {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Bienvenido a tu cajero automático");
        int saldo = 1000;
        System.out.println("Saldo inicial = " + saldo);
        int opcion;
        int retirada;
        int ingreso;

        do{

            System.out.println("  ---MENU----");
            System.out.println(" 1. Consultar saldo\n 2. Retirar dinero\n 3. Depositar dinero\n 4. Salir");

            System.out.println("Elige una opcion");
            opcion = teclado.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Tu saldo acutal es de: " + saldo + "$");
                    break;

                case 2:
                    System.out.println("¿Cuanto dinero deseas retirar?");
                    retirada = teclado.nextInt();
                    while(retirada>saldo){
                        System.out.println("Saldo insuficiente");
                        System.out.println("¿Cuanto dinero deseas retirar?");
                        retirada = teclado.nextInt();   // volver a pedir, recuerda que esto me dio poroblemas por que se me repetia el bucle o hacia bucle infinito
                        break;
                    }

                    saldo = saldo - retirada;
                    System.out.println("Retiro exitoso, has retirado: " + retirada + "$");
                    System.out.println("Nuevo saldo:" + saldo + "$" );
                    break;

                case 3:
                    System.out.println("Cuanto dinero deseas ingresar?");
                    ingreso = teclado.nextInt();
                    saldo = saldo + ingreso;
                    System.out.println("Ingreso exitoso");
                    System.out.println("Nuevo saldo: " + saldo + "$");
                    break;

                case 4:
                    System.out.println("Gracias por usar el cajero. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opcion incorrecta");

            }

    }while(opcion != 4 );

}}
