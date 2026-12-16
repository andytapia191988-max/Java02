package Atg.dominio;

// Importaciones
import java.math.BigDecimal;

public class Producto {

    // Atributos
    private int idProducto;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private int cantidad;

    // Constructor
    public Producto(
        int idProducto,
        String nombre,
        String descripcion,
        BigDecimal precio,
        int cantidad)
    {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Metodos getters
    public int getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }
}