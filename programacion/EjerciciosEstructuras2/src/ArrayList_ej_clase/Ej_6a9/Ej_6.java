package ArrayList_ej_clase.Ej_6a9;

import java.util.ArrayList;
import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.setOut;

public class Ej_6 {
    static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Coche coche1 = new Coche("Mercedes Benz","SR10", 200, "DF1234");
        Coche coche2 = new Coche("Audi", "F12", 200, "DF1234");
        Coche coche3 = new Coche("BMW", "X12", 300, "DF1234");
        ArrayList<Coche> coches = new ArrayList<>();
        coches.add(coche1);
        coches.add(coche2);
        coches.add(coche3);


        System.out.println("coches: ");
        for (int i = 0; i < coches.size(); i++) {
            System.out.print("Marca: " + coches.get(i).getMarca() + " ");
            System.out.print("Modelo: " + coches.get(i).getModelo() + " ");
            System.out.print("Caballos: " + coches.get(i).getCaballos() + " ");
            System.out.println("Matricula: " + coches.get(i).getMatricula() + " ");
        }


        System.out.println("Escribe una marca para buscar");
        String busquedaMarca = teclado.nextLine();
        for (int j = 0; j < coches.size(); j++) {
            if (busquedaMarca.equals(coches.get(j).getMarca())){
                System.out.print(coches.get(j).getMarca());
                System.out.print(coches.get(j).getModelo());
                System.out.print(coches.get(j).getCaballos());
                System.out.print(coches.get(j).getMatricula());
            }else if (!busquedaMarca.equals(coches.get(j).getMatricula())){
            System.out.println("no encontrada");
        }

        }

        System.out.println("Escribe una matricula para buscar");
        String busquedaMatricula = teclado.nextLine();
        for (int k = 0; k < coches.size(); k++) {
            if (busquedaMatricula.equals(coches.get(k).getMatricula())){
                System.out.print(coches.get(k).getMarca());
                System.out.print(coches.get(k).getModelo());
                System.out.print(coches.get(k).getCaballos());
                System.out.print(coches.get(k).getMatricula());
            }else if (!busquedaMatricula.equals(coches.get(k).getMatricula())){
                System.out.println("no encontrada");
            }

        }




    }
}






