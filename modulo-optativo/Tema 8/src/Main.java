public class Main {
    public static void main(String[] args) {

        //indico cuantos string se vana  pode guardar
        String[] nombre = new String[5];  //esto inicializa un armario de 5 huecos
        //[null null,null, null, null] guardará 5 strings null
        nombre[4] = "Raul";   // asino un valor a la posicion 5
        nombre[0] = "Jorge";  // para guardar en la ltima posicion si no conozco la longitud usas .lenth -1 ya que siempre empezará por 0 pero el lenth empieza a contar por 1
        nombre[nombre.length -1] = "Borja";

        int[] edades = new int[5];


        //[0,0,0,0,0]
        boolean[]aciertos = new boolean[5];
        //[false,false,false,false, false*

        // en vez de decir cuantos huecos hay , reserva datos en las posiciones indicadas directamente
        //son incompatibles, tambine se puede poner: int[] numero = {1,2,3,4,5} pero recomendable escribirlo siempre
        String[] clase =new[]{"Borja", "Maria", "Lucas","Pedro"};
        System.out.println("la longitud del array es: " + clase.length);
        System.out.println("la longitud del array es  " + clase.);
        //para recorrer:
        for (int i = 0; i< clase.length; i++);
        //para recorrer la lista al reves
        for (int j = clase.length-1; j>=0 ; j--)

            for( String element : clase ){   // despues de lo sdos puntos pones variable que vas a recorrer, a la izquierda te inventas un nombre, element por ejemplo element -> debe llevar el tipo del array que recorre
                System.out.println(element);
        }


        int[] numero = new int[]{1,2,3,4,5};



        boolean[] aciertosOK == new boolean[]{false,true,true,true,false};

        //acciones sobre un array: rellenar, modificar un valor,consultar y conocer la longitud
        //no puedes eliminar una posicion



        String[] clase =new[]{"Borja", "Maria", null,"Pedro"};
        for (int i=0; i<clase.length; i++){
            if(clase[i]==null){
                clase[i] == "Dato";
                break;
            }


        }





    }
}
