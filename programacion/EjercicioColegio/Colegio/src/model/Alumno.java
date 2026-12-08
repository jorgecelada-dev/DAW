package model;
//molde de lo que ser,a un objeto ->clase

import utils.NotaExcepcion;

public class Alumno {
    //atributos

    private String nombre, dni;          //encapsulamiento(cada clase trabaja con sus atributos y caracteristicas)
    private double nota;
    // constructores

    public Alumno(){}

    public Alumno(String nombre, String dni){
        this.nombre = nombre;
        this.dni = dni;


    }
    // metodos (getter, setter)

    public void mostrarDatos(){
        System.out.println("nombre = " + nombre);
        System.out.println("dni= " + dni);
        System.out.println("nota = " + nota);

    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public double getNota() {
        return nota;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setNota(double nota) throws NotaExcepcion {
        if(nota<0 || nota>10){
            throw new NotaExcepcion("Nota invalida");

        }
        this.nota = nota;
    }
}
