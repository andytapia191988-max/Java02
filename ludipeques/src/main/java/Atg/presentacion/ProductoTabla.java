package Atg.presentacion;

import Atg.dominio.Producto;

/** Columnas y conversion de Producto compartidas por Swing y HTML. */
public final class ProductoTabla {

    private ProductoTabla() {}

    public static String[] columnas() {
        return new String[] {"ID", "Nombre", "Descripcion", "Precio", "Cantidad"};
    }

    public static Object[] fila(Producto producto) {
        return new Object[] {
            producto.getIdProducto(),
            producto.getNombre(),
            producto.getDescripcion(),
            producto.getPrecio().toPlainString(),
            producto.getCantidad()
        };
    }
}
