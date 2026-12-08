package Ejercicios_arraylist.Ejercicio5_arraylist;

public class Estudiante {

    //atributos

    private String nombre;
    private double nota;

    //constructores

    public Estudiante(String nombre, double nota){
        this.nombre = nombre;
        this.nota = nota;

    }

    //métodos


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
}
