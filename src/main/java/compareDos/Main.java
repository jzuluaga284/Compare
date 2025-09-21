package compareDos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String [] args){

        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Manzanas", 1.99, 50));
        productos.add(new Producto("Naranjas", 2.49, 30));
        productos.add(new Producto("Plátanos", 0.99, 100));
        productos.add(new Producto("Peras", 2.99, 20));

        Comparator<Producto> comparadorPrecioAsc = new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return Double.compare(p1.getPrecio(), p2.getPrecio());
            }
        };

        Comparator<Producto> comparadorPrecioDesc = new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return Double.compare(p2.getPrecio(), p1.getPrecio());
            }
        };

        Comparator<Producto> comparadorNombre = new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return p1.getNombre().compareTo(p2.getNombre());
            }
        };

        Comparator<Producto> comparadorCantidad = new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return Integer.compare(p1.getCantidad(), p2.getCantidad());
            }
        };
        /**
         * El método compare es parte de la interfaz Comparator y se utiliza para definir un orden externo o
         * alternativo a la ordenación natural de los objetos. Implementas esta interfaz
         * cuando necesitas comparar dos objetos de una clase de una manera específica sin modificar
         * dejuu8jsu orden natural o sin tener acceso al código de la clase.
         */
        Collections.sort(productos, comparadorPrecioDesc);
        System.out.println("Ordenados por precio ascendente:");
        for (Producto p : productos) {
            System.out.println(p);
        }

    }
}
