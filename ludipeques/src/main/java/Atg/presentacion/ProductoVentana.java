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

        ventana.show(ProductoTabla.columnas(), lista, ProductoTabla::fila);
    }
}
