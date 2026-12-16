package Atg.infraestructura;

// Importaciones
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import Atg.dominio.Producto;

public class ProductoRepositorioTXT implements ProductoRepositorio {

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

            contador++;

            String[] campos = fila.split(";");

            String nombre = campos[0];
            String descripcion = campos[1];
            BigDecimal precio = new BigDecimal(campos[2]);
            int cantidad = Integer.parseInt(campos[3]);

            Producto producto = new Producto(
                contador,
                nombre,
                descripcion,
                precio,
                cantidad
            );

            lista.add(producto);
        }

        return lista;
    }
}