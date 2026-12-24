import model.Alumno;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args){
        ArrayList<Alumno> lista = new ArrayList<>();

        ArrayList<Alumno> alumnos = new ArrayList<>();

        alumnos.add(new Alumno("Carlos", "García", "carlos@gmail.com", "12345678A", 7.5));
        alumnos.add(new Alumno("María", "Fernández", "maria@gmail.com", "23456789B", 8.2));
        alumnos.add(new Alumno("Javier", "Martínez", "javier@gmail.com", "34567890C", 6.8));
        alumnos.add(new Alumno("Lucía", "Pérez", "lucia@gmail.com", "45678901D", 9.1));
        alumnos.add(new Alumno("Pablo", "Rodríguez", "pablo@gmail.com", "56789012E", 5.7));
        alumnos.add(new Alumno("Laura", "Sánchez", "laura@gmail.com", "67890123F", 8.7));
        alumnos.add(new Alumno("David", "López", "david@gmail.com", "78901234G", 6.4));
        alumnos.add(new Alumno("Ana", "Gómez", "ana@gmail.com", "89012345H", 9.5));
        alumnos.add(new Alumno("Daniel", "Ruiz", "daniel@gmail.com", "90123456J", 7.2));
        alumnos.add(new Alumno("Sara", "Hernández", "sara@gmail.com", "11234567K", 8.9));
        alumnos.add(new Alumno("Adrián", "Jiménez", "adrian@gmail.com", "22345678L", 4.8));
        alumnos.add(new Alumno("Paula", "Moreno", "paula@gmail.com", "33456789M", 7.9));
        alumnos.add(new Alumno("Sergio", "Álvarez", "sergio@gmail.com", "44567890N", 6.1));
        alumnos.add(new Alumno("Elena", "Romero", "elena@gmail.com", "55678901P", 9.3));
        alumnos.add(new Alumno("Mario", "Navarro", "mario@gmail.com", "66789012Q", 5.9));
        alumnos.add(new Alumno("Claudia", "Torres", "claudia@gmail.com", "77890123R", 8.4));
        alumnos.add(new Alumno("Alejandro", "Domínguez", "alejandro@gmail.com", "88901234S", 7.1));
        alumnos.add(new Alumno("Carmen", "Vázquez", "carmen@gmail.com", "99012345T", 9.7));
        alumnos.add(new Alumno("Diego", "Castro", "diego@gmail.com", "10234567V", 6.6));
        alumnos.add(new Alumno("Irene", "Ortega", "irene@gmail.com", "21345678W", 8.0));

        //mostrar todos los alumnos
/*
        for (Alumno item: alumnos){
            item.mostrarDatos();

        }
        alumnos.forEach(Alumno::mostrarDatos);

        ArrayList<Alumno> suspensos = (ArrayList<Alumno>) alumnos.stream().filter(item-> item.getNota()<5).toList();

        //funcion  landa:    (param) -> {body}

        */


        System.out.println(alumnos.stream().mapToDouble(Alumno::getNota).average().getAsDouble() );



        }


    }


