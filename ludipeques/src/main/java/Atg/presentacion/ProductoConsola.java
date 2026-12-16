package Atg.presentacion;

// Importaciones
import java.util.List;

import Atg.dominio.Producto;

public class ProductoConsola {

    // Metodos
    public void show(List<Producto> lista) {

        System.out.println("Lista de productos de LudiPeques");

        for (Producto producto : lista) {

            System.out.println(
                producto.getIdProducto() + ") " +
                producto.getNombre() + " " +
                producto.getDescripcion() +
                " Precio: $" +
                String.format("%.2f", producto.getPrecio()) +
                " Unidades disponibles: " +
                producto.getCantidad()
            );
        }
    }
}