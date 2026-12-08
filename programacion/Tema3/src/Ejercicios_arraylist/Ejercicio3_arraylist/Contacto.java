package Ejercicios_arraylist.Ejercicio3_arraylist;

public class Contacto {

    private int numero;

    private String nombre;

    //constructores

    public Contacto(String nombre, int numero){
        this.nombre=nombre;
        this.numero=numero;
    }

    //metodos


    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
