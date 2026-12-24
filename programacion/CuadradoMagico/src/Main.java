public class Main {

    static int[][] cuadrado = new int[3][3];

    public static void main(String[] args) {



        esMagico();
        rellenarCuadrado();
        mostrardatos();
    }

    public static void  rellenarCuadrado(){
        for (int i = 0; i < cuadrado.length; i++) {
            for (int j = 0; j < cuadrado[i].length; j++) {
                int aleatorio;

                do{
                    aleatorio = (int) (Math.random() * 21);
                }while (buscarRepetido(aleatorio));
                cuadrado[i][j] = aleatorio;
            }
        }

    }

    public static boolean esMagico(){                  //la suma de las columnas y filas siempre suman lo mismo
        int magico = 0;
        for (int i = 0; i < cuadrado.length; i++) {
            magico += cuadrado[i][0];

        }
        // cuenta si las filas son magicas
        for (int[] row : cuadrado ) {
            int comprobarMagico = 0;
            for (int item : row){
                comprobarMagico += item;
            }
            if (comprobarMagico != magico)
                return false;


        }



        System.out.println(magico);
        return true;


    }





    public static boolean buscarRepetido(int item){

        for (int [] row: cuadrado) {
            for (int col: row){
                if (col == item)
                    return true;
            }
            System.out.println(" ");

        }
        return false;


    }


    public static void mostrardatos() {
        for (int [] row: cuadrado) {
            for (int col: row){
                System.out.print(col + " ");
            }
            System.out.println(" ");

        }

    }














}