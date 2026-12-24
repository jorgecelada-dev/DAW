package ArrayList_ej_clase;

import java.util.ArrayList;

public class Ej_3 {
    public static void main(String[] args) {

        ArrayList<String>alumnos = new ArrayList<>();
        alumnos.add("Jorge");
        alumnos.add("Javier");
        alumnos.add("Joaquin");
        alumnos.add("Jara");
        alumnos.add("Juan");
        alumnos.add("Jimena");

        String alumnoaleatorio;

        int i= (int)(Math.random()* alumnos.size());
        alumnoaleatorio = alumnos.get(i);



        System.out.println("alumno aleatorio: " + alumnoaleatorio);





    }
}
