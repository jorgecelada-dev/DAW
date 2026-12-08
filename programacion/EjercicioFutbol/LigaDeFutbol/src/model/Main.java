package model;

import util.Posiciones;

public class Main {

    public static void main(String[] args) {


        String[] posiciones = new String[]{"POR","DEL","DEF","MED"};
        //enums: objetos que tienen valor fijo

        Jugador vinicius = new Jugador(123456, "Vinicius", "Junior", Posiciones.DEL, 7000000);
        Jugador lamine = new Jugador(11111, "Lamine", "Yamal", Posiciones.DEL, 8700000);
        Jugador cristiano = new Jugador(54321, "Cristiano", "Ronaldo",99000000 , Posiciones.DEL, 93);
        Equipo madrid = new Equipo("Real Madrid", 3999999);

        cristiano.mostrarDatos();


    }
}
