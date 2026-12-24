package Arrays_ej_clase;

import java.sql.SQLOutput;

public class Ej_4 {


    public static void main(String[] args) {


        int[] num = new int[20];
        int[] cuad = new int[20];
        int[] cubo = new int[20];

        System.out.println("Salida en columnas");
        for (int i = 0; i < num.length; i++) {

            num[i] = (int)(Math.random()*101);
            cuad[i] = num[i] * num[i];
            cubo[i] = num[i]*num[i]*num[i];


        }
        for (int t = 0; t < num.length; t++) {
            System.out.println(num[t] + "\t" + cuad[t] + "\t" + cubo[t]);


        }
    }
}

