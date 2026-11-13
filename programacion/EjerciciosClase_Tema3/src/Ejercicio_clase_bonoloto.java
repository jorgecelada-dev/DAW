//ejercicio bonoloto clase

import java.util.Arrays;

public class Ejercicio_clase_bonoloto {
    public static void main(String[] args) {
        int[] cartonBonoloto = new int[5];

        for(int i=0; i < cartonBonoloto.length; i++){
            int aleatorio;
            do{
                aleatorio = (int) (Math.random() * 10) + 1;
            }while (numeroIgual(cartonBonoloto, aleatorio));
            cartonBonoloto[i] = aleatorio;

        }


        for(int item: cartonBonoloto) {
            System.out.print(item + "  ");
        }

    }


    //creamos unmetodo estatico por que lo llamamos desde aqui para que devuelva unbooleano cuando el numero se repite

    public static void numeroIgual(int[] carton, int numero){
        for(int item : carton){
            if (item == numero){
                return true;

            }

        }


    }
}
