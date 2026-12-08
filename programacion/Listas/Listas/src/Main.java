import java.util.ArrayList;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> listaNombres = new ArrayList<>();
        listaNombres.add("Jorge");
        listaNombres.add("Carlos");
        listaNombres.add("Naomi");
        listaNombres.add("Pabloo");
        listaNombres.add("Sara");
        listaNombres.add("Yeresa");

        listaNombres.removeIf(new Predicate<String>(){
            @Override
            public boolean test(String item){
                return item.charAt(0) == 'J';
            }
        });


        for (int i = 1; i < listaNombres.size(); i++) {
            if(listaNombres.get(i).charAt(0) == 'j'){
                listaNombres.remove(i);
            }
        }
        for (String item: listaNombres){
            System.out.println(item);
        }


        System.out.println("Elemento borrado correctamente, ya no tienes a " +listaNombres.remove(1));


        System.out.println("El tamaño actual de la lisa es : " + listaNombres.size());


    }
}
