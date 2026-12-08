package Ejercicios_arraylist;
import java.util.ArrayList;

public class Ejercicio1_arraylist {
    public static void main(String[] args){
        ArrayList<String> tareas = new ArrayList<>();
        tareas.add("Estudiar Java");
        tareas.add("Hacer la compra");
        tareas.add("Paracticar ejercicios");
        tareas.add("Leer");
        System.out.println("tareas restantes: " + tareas.size());

        for (int i = 0; i < tareas.size(); i++) {
            System.out.println((i+1) + ": " + tareas.get(i));

        }
        tareas.remove(2);
        System.out.println("tareas restantes: " + tareas.size());
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println((i+1) + ": " + tareas.get(i));

        }

    }
}
