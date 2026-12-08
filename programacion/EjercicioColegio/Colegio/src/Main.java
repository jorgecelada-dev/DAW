import model.Alumno;
import controler.Colegio;
import utils.NotaExcepcion;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Colegio ThePower = new Colegio("ThePower");
        try (Scanner scanner = new Scanner(System.in) {

            int opcion;

            do{
                System.out.println("1. Agregar alumno");
                System.out.println("2. Expulsar alumno");
                System.out.println("2. Buscar alumno");
                System.out.println("4. Mostrar alumno");
                System.out.println("5. Calificar alumno");
                System.out.println("6. Ordenar aprobados 7 suspensos");
                System.out.println("7. Salir");
                System.out.println("Elige la opcion que quieres hacer");

                opcion = scanner.nextInt();
                switch (opcion) {
                    case 1 -> {
                        System.out.println("indica el nombre del alumno");
                        String nombre = scanner.next();
                        System.out.println("indica el dni");
                        String dni = scanner.next();
                        Alumno alumno = new Alumno(nombre, dni);
                        if (ThePower.inscribirAlumno(alumno)) {
                            System.out.println("Agregado correcamente");
                        } else {
                            System.out.println("Farllo al agregar");
                        }
                    }
                    case 2 -> {
                        System.out.println("indica el dni del alumno a eliminar");
                        String dni = scanner.next();
                        Alumno eliminado = ThePower.eliminarAlumno(dni);
                        if (eliminado != null) {
                            System.out.println("El alumno a sido eliinado correctamnte" + eliminado.getNombre());

                        } else {
                            System.out.println("no hay aluno con ese dni");
                        }

                    }
                    case 3 -> {
                        System.out.println("indica el dni del usuario que uqieres buscar");
                        String dni = scanner.next();
                        Alumno alumnoEncontrado = ThePower.buscarAlumno(dni);
                        if (alumnoEncontrado != null) {
                            System.out.println("ls datos del alumno encontrado son:");
                            alumnoEncontrado.mostrarDatos();
                        } else {
                            System.out.println("El dni no esta´en la lista");
                        }
                    }
                    case 4 -> {
                        ThePower.mostrarAlumno();
                    }
                    case 5 -> {
                        System.out.println("Indica el alumno que quieres calificar");
                        String dni = scanner.next();
                        boolean fallo = false;
                        do {
                            System.out.println("Indica la nota que quieres calificar");
                            double nota = scanner.nextDouble();
                            try {
                                ThePower.calificarAlumno(dni, nota);
                                fallo = false;
                            } catch (NotaExcepcion e) {
                                System.out.println(e.getMessage());
                                fallo = true;
                            }

                        } while (fallo);


                    }
                    case 6 -> {
                    ThePower.ordenarNotas();}
                    case 7 -> {
                        System.out.println("saliendo");}
                }
                }


                }


            }
        }