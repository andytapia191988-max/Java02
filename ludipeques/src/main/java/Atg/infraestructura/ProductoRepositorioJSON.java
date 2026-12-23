package Atg.infraestructura;

// Importaciones
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import Atg.dominio.Producto;

public class ProductoRepositorioJSON extends RepositorioArchivo<Producto> implements ProductoRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public ProductoRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    @Override
    public List<Producto> getAll() throws Exception {

        List<Producto> lista = new ArrayList<>();

        String contenido =
            Files.readString(Path.of(nombreArchivo));

        JsonArray datos =
            JsonParser.parseString(contenido).getAsJsonArray();

        int contador = 0;

        for (JsonElement elemento : datos) {

            contador++;

            JsonObject fila = elemento.getAsJsonObject();

            int id = fila.has("idProducto")
                ? fila.get("idProducto").getAsInt() : contador;
            String nombre = fila.get("nombre").getAsString();
            String descripcion = fila.get("descripcion").getAsString();
            BigDecimal precio = fila.get("precio").getAsBigDecimal();
            int cantidad = fila.get("cantidad").getAsInt();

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
        ArchivoDatos.guardarJSON(nombreArchivo, registros);
    }
}
