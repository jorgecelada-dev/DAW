package Arrays_ej_clase;

public class Ej_6 {
    public static void main (String[] args){

        int[] lista = new int [20];   //array
        int modificacion = 0;  //contador modif


        System.out.print("Array inicial:");

        for (int i = 0; i < lista.length; i++) {    //recorre el array y añade valores
            lista[i] = (int)(Math.random()*30);   // de 1 a 30
            System.out.print(" ");
            System.out.print(lista[i]);
        }
        System.out.println(" ");
        System.out.print("Array final:  ");

        for (int i = 0; i < lista.length; i++) {


           if(lista[i] == 6){
                lista[i] = 8;
                modificacion++;


            } else if (lista[i] == 7) {
                lista[i] = 15;
                modificacion++;

            }else if(lista[i] == 20){
                lista[i] = 10;
                modificacion++;

            }else if(lista[i]%2 == 0){
                lista[i] = lista[i]-1;
                modificacion++;

            }
            System.out.print(" ");

            System.out.print(lista[i]);
        }


        System.out.println(" ");
        System.out.print("Cantidad de modificaciones: " + modificacion);
    }
}
