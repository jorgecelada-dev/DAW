package model;

import util.Posiciones;

public class Jugador {
    private String nombre, apellido;
    private int goles, calidad, precio;
    private Posiciones posicion;
    private boolean estrella;
    private int id;

    //constructores

    public Jugador(){};
    public Jugador(int id, String nombre, String apellido, int precio, Posiciones posicion, int calidad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.calidad = calidad;
        this.precio = precio;
        this.posicion = posicion;

        if(calidad>91){
            estrella = true;
        }
    }

    public Jugador(int id, String nombre, String apellido, Posiciones posicion, int precio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
        this.precio = precio;
        this.calidad = (int)(Math.random()*21)+60;
        if(calidad>91){
           estrella = true;
        }
    }

    public void mostrarDatos(){
        System.out.println("nombre: " + nombre);
        System.out.println("apellido: " + apellido);
        System.out.println("precio: " + precio);
        System.out.println("calidad: " + calidad);
        System.out.println("goles: " + goles);
        System.out.println("posicion: " + posicion.getNombre());
        System.out.println("estrella: "+ estrella);
    }



    //metodos getter, setter


    public boolean isEstrella() {
        return estrella;
    }

    public void setEstrella(boolean estrella) {
        this.estrella = estrella;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        this.goles = goles;
    }

    public int getCalidad() {
        return calidad;
    }

    public void setCalidad(int calidad) {
        this.calidad = calidad;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public Posiciones getPosicion() {
        return posicion;
    }

    public void setPosicion(Posiciones posicion) {
        this.posicion = posicion;
    }
}

