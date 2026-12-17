package Atg.presentacion;

import Atg.aplicacion.RegistroGestion;
import Atg.dominio.Producto;

import javax.swing.JPanel;

public class ProductoFormulario {

    public JPanel crear(RegistroGestion<Producto> registro) {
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
