package Atg.infraestructura;

import Atg.dominio.Producto;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductoRepositorioDB extends RepositorioDB<Producto> implements ProductoRepositorio {

    private static final String GUARDAR = """
        INSERT INTO producto (idProducto, nombre, descripcion, precio, cantidad)
        VALUES (?, ?, ?, ?, ?) AS nuevo
        ON DUPLICATE KEY UPDATE nombre = nuevo.nombre, descripcion = nuevo.descripcion,
        precio = nuevo.precio, cantidad = nuevo.cantidad
        """;

    public ProductoRepositorioDB(ConexionDB conexion) {
        super(conexion, "producto", "idProducto", GUARDAR, Producto::getIdProducto);
    }

    @Override
    protected Producto leerFila(ResultSet fila) throws SQLException {
        return new Producto(
            fila.getInt("idProducto"),
            fila.getString("nombre"),
            fila.getString("descripcion"),
            fila.getBigDecimal("precio"),
            fila.getInt("cantidad")
        );
    }

    @Override
    protected void asignar(PreparedStatement sentencia, Producto producto) throws SQLException {
        sentencia.setInt(1, producto.getIdProducto());
        sentencia.setString(2, producto.getNombre());
        sentencia.setString(3, producto.getDescripcion());
        sentencia.setBigDecimal(4, producto.getPrecio());
        sentencia.setInt(5, producto.getCantidad());
    }
}
