package ArrayList_ej_clase;

import java.util.ArrayList;

public class Ej_4 {
    static void main(String[] args) {

        ArrayList<Integer>numeros1 = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            numeros1.add((int)(Math.random()*100));  // 0,1
        }


        ArrayList<Integer>numeros2 = new ArrayList<>();
        for (int j = 0; j < 20; j++) {
            numeros2.add ((int)(Math.random()*100));
        }

        System.out.println( "A: " + numeros1);
        System.out.println( "B: " + numeros2);




        int mismaPosicion = 0;

        for (int n = 0; n < 20; n++) {
            if(numeros1.get(n).equals(numeros2.get(n))){
                mismaPosicion++;
            }
        }

        System.out.println("Coincidencias en la misma posicion: " + mismaPosicion);




    }
}
