package Atg.presentacion;

import Atg.aplicacion.RegistroTemporal;
import Atg.dominio.Producto;

import java.util.List;
import javax.swing.JPanel;

public class ProductoFormulario {

    public JPanel crear(List<Producto> productos) {
        RegistroTemporal<Producto> registro =
            new RegistroTemporal<>(productos, Producto::getIdProducto);

        String[] columnas = {"ID", "Nombre", "Descripcion", "Precio", "Cantidad"};

        return new PanelFormulario<>("producto", columnas, registro,
            this::construir, this::convertir);
    }

    private Producto construir(String[] valores) {
        return new Producto(
            ValidacionFormulario.enteroPositivo(valores[0], "ID"),
            ValidacionFormulario.obligatorio(valores[1], "el nombre"),
            ValidacionFormulario.obligatorio(valores[2], "la descripcion"),
            ValidacionFormulario.precio(valores[3]),
            ValidacionFormulario.enteroNoNegativo(valores[4], "Cantidad")
        );
    }

    private Object[] convertir(Producto producto) {
        return new Object[] {
            producto.getIdProducto(),
            producto.getNombre(),
            producto.getDescripcion(),
            producto.getPrecio().toPlainString(),
            producto.getCantidad()
        };
    }
}
