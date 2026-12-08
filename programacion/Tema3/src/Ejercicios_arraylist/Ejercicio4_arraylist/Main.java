package Ejercicios_arraylist.Ejercicio4_arraylist;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

        Producto cafe = new Producto("Café", 2.5,5);
        Producto chocolate = new Producto("Chocolate", 3,2);
        Producto carne = new Producto("Carne", 6.5,10);

        ArrayList<Producto> productos = new ArrayList<>();
        productos.add(cafe);
        productos.add(chocolate);
        productos.add(carne);

        double precio = 0;
        double preciototal = 0;

        System.out.println("Inventario: ");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println(productos.get(i).getNombre() + " - " +  productos.get(i).getPrecio() + "$ - " +  productos.get(i).getCantidad() + " uds" );
            precio = productos.get(i).getPrecio() * productos.get(i).getCantidad();
            preciototal = preciototal + precio;
            System.out.println("Precio producto: " + precio);
        }
        System.out.println("Precio total: " + preciototal);

    }
}
