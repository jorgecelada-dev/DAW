package Ejercicios_arraylist.Ejercicio3_arraylist;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Contacto jorge = new Contacto("Jorge", 682548465);
        Contacto alex = new Contacto("Alex", 68555565);
        Contacto pablo = new Contacto("Pablo", 12345678);

        ArrayList<Contacto> contactos = new ArrayList<>();
        contactos.add(jorge);
        contactos.add(alex);
        contactos.add(pablo);

        System.out.println("Contactos: ");

        for (int i = 0; i < contactos.size(); i++) {
            System.out.println(contactos.get(i).getNombre() + " - " + contactos.get(i).getNumero());

        }

        Scanner teclado = new Scanner(System.in);

        System.out.println("Escribe el nombre de un contacto");
        String busqueda = teclado.nextLine();
        boolean encontrado = false;
        int posicionEncontrado = 0;

        for (int i = 0; i < contactos.size(); i++) {
            if(busqueda.equalsIgnoreCase(contactos.get(i).getNombre()) ){
                encontrado = true;
                posicionEncontrado = i;
            }
        }
        if (encontrado == true){
            System.out.println("Contacto encontrado: " + contactos.get(posicionEncontrado).getNombre() + " - " + contactos.get(posicionEncontrado).getNumero());

        }else System.out.println("Contacto no encontrado: " + busqueda);









    }
}
