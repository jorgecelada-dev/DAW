package Ejercicios_arraylist.Ejercicio5_arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        int opcion;

        ArrayList<Estudiante> estudiantes = new ArrayList<>();     //arraylist creado vacio

        Estudiante jorge = new Estudiante("Jorge", 8.5);
        estudiantes.add(jorge);
        do{

            System.out.println(" 1. Añadir Estudiante\n 2. Mostrar estudiantes \n 3. Modificar nota\n 4. Mostrar estadísiticas\n 5. Salir");
            System.out.println("Elige una opcion");
            opcion = teclado.nextInt();
            switch (opcion){
                case 1:   //añadir estudiante

                    System.out.println("Introduce el nombre del nuevo alumno: ");
                    String nombreNuevo = teclado.next();


                    System.out.println("Introduce la nota del nuevo alumno: ");
                    double notaNueva = teclado.nextDouble();

                    Estudiante estudianteNuevo = new Estudiante(nombreNuevo, notaNueva);
                    estudiantes.add(estudianteNuevo);
                    System.out.println("Estudiante añadido");
                    break;


                case 2:

                    for (int i = 0; i < estudiantes.size(); i++) {
                        System.out.println("Nombre: " + estudiantes.get(i).getNombre() + " - Nota: " + estudiantes.get(i).getNota());// mostrar todos los estudiantes

                    }

                    break;

                case 3: // buscar un estudiante y modificar su nota
                    boolean encontrado = false;
                    int posicionBuscado = -1;  // si no lo igualo me dice que no puede inicializar sin un valor
                    System.out.println("escribe el nombre del alumno que deseas comprobar");
                    String buscarAlumno = teclado.next();

                    for (int i = 0; i < estudiantes.size(); i++) {
                        if(buscarAlumno.equalsIgnoreCase(estudiantes.get(i).getNombre())){
                            posicionBuscado = i;
                            encontrado = true;
                        }
                    }
                        if(encontrado == true){

                            System.out.println("El estudiante " + buscarAlumno + " si esta registrado como alumno");
                            System.out.println("Nombre: " + estudiantes.get(posicionBuscado).getNombre() + " - Nota: " + estudiantes.get(posicionBuscado).getNota());

                            System.out.println("Escriba la nueva nota modificada");
                            double nuevaNota = teclado.nextDouble();
                            estudiantes.get(posicionBuscado).setNota(nuevaNota);
                        }else System.out.println("Ningun estudiante con ese nombre registrado");


                    break;

                case 4: // mostrar la media y cuantos estudiantes han aprobado
                    break;




            }




        }while(opcion!=5);
        System.out.println("Aplicacion cerrada");


















    }


}
