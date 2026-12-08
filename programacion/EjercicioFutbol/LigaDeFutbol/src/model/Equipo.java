package model;

import java.util.ArrayList;

public class Equipo {

    private String nombre;

    public int puntos;

    private int presupuesto;

    private ArrayList<Jugador> plantilla;

    //contructores

    public Equipo(){};

    public Equipo(String nombre, int presupuesto){
        this.nombre = nombre;
        this.presupuesto = presupuesto;
    }

    public Equipo(String nombre, int presupuesto, ArrayList<Jugador> plantilla){
        this.nombre = nombre;
        this.presupuesto = presupuesto;
        this.plantilla = plantilla;

    }

//metodos (funcionalidadeds: fichar jugadores, vender)

    public void ficharJugador(Jugador jugador){

        //3 jugadores por plantilla no mas, con presupuesto suficiente

        if(plantilla.size() < 3 && presupuesto >= jugador.getPrecio()){
            this.plantilla.add(jugador);
            presupuesto -= jugador.getPrecio();
            System.out.println("Jugador fichado");

        }else{
            System.out.println("No ha sido posible fichar al jugador");
        }

    }

    //vender jugador

    public void venderJugador(int id){
        Jugador jugador = buscarJugador(id);
        if(jugador != null){
            presupuesto+= jugador.getPrecio();
            plantilla.remove(jugador);
            System.out.println("jugador" + jugador.getNombre() + "vendido");

        }else{
            System.out.println("no se puede vender, no esta e plantilla");
        }



    }
    //plantilla
    public void mostrarPlantilla(){
        System.out.println("mostrando plantilla de equipo" + nombre);
        for ( Jugador item:plantilla){
            item.mostrarDatos();
        }


    }

    //buscar
    private void buscarJugador(int id){
        for (Jugador item : plantilla) {
            if (item.getId()== id){
                return item;
            }
            return null;

        }
    }










//metodos get set
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public int getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(int presupuesto) {
        this.presupuesto = presupuesto;
    }

    public ArrayList<Jugador> getPlantilla() {
        return plantilla;
    }

    public void setPlantilla(ArrayList<Jugador> plantilla) {
        this.plantilla = plantilla;
    }
}
