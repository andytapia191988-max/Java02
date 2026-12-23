package Atg.infraestructura;

// Importaciones
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import Atg.dominio.Producto;

public class ProductoRepositorioTXT extends RepositorioArchivo<Producto> implements ProductoRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public ProductoRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    @Override
    public List<Producto> getAll() throws Exception {

        List<Producto> lista = new ArrayList<>();

        List<String> contenido =
            Files.readAllLines(Path.of(nombreArchivo));

        int contador = 0;

        for (String fila : contenido) {

            if (fila.isBlank()) continue;
            contador++;

            String[] campos = fila.split(";", -1);
            // Formato anterior: cuatro campos; formato nuevo: ID y cuatro campos.
            if (campos.length != 4 && campos.length != 5) {
                throw new IllegalArgumentException("Fila de producto no valida: " + contador);
            }
            int inicio = campos.length == 5 ? 1 : 0;
            int id = inicio == 1 ? Integer.parseInt(campos[0]) : contador;
            String nombre = campos[inicio];
            String descripcion = campos[inicio + 1];
            BigDecimal precio = new BigDecimal(campos[inicio + 2]);
            int cantidad = Integer.parseInt(campos[inicio + 3]);

            Producto producto = new Producto(
                id,
                nombre,
                descripcion,
                precio,
                cantidad
            );

            lista.add(producto);
        }

        return lista;
    }

    @Override
    protected void guardarTodos(List<Producto> registros) throws Exception {
        List<String> filas = new ArrayList<>();
        for (Producto producto : registros) {
            filas.add(ArchivoDatos.filaTXT(
                String.valueOf(producto.getIdProducto()), producto.getNombre(),
                producto.getDescripcion(), producto.getPrecio().toPlainString(),
                String.valueOf(producto.getCantidad())
            ));
        }
        ArchivoDatos.guardarTXT(nombreArchivo, filas);
    }
}
