package Atg.presentacion;

// Importaciones
import java.util.List;
import Atg.dominio.Producto;

public class ProductoVentana {

    // Atributos
    private VentanaTabla ventana;

    // Constructor
    public ProductoVentana(String titulo, int ancho, int alto) {
        this.ventana = new VentanaTabla(titulo, ancho, alto);
    }

    // Metodos
    public void show(List<Producto> lista) {

        // Configuracion de las columnas
        String[] columnas = {
            "ID",
            "Nombre",
            "Descripcion",
            "Precio",
            "Cantidad"
        };

        // Presentacion de los productos
        ventana.show(columnas, lista, producto -> new Object[] {
            producto.getIdProducto(),
            producto.getNombre(),
            producto.getDescripcion(),
            producto.getPrecio(),
            producto.getCantidad()
        });
    }
}