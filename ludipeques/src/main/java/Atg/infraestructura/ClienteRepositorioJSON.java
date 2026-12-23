package Atg.infraestructura;

// Importaciones
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import Atg.dominio.Cliente;

public class ClienteRepositorioJSON extends RepositorioArchivo<Cliente> implements ClienteRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    @Override
    public List<Cliente> getAll() throws Exception {

        List<Cliente> lista = new ArrayList<>();

        String contenido =
            Files.readString(Path.of(nombreArchivo));

        JsonArray datos =
            JsonParser.parseString(contenido).getAsJsonArray();

        for (JsonElement elemento : datos) {

            JsonObject fila = elemento.getAsJsonObject();

            Cliente cliente = new Cliente(
                fila.get("idCliente").getAsInt(),
                fila.get("cedula").getAsString(),
                fila.get("nombre").getAsString(),
                fila.get("telefono").getAsString(),
                fila.get("email").getAsString(),
                fila.get("direccion").getAsString()
            );

            lista.add(cliente);
        }

        return lista;
    }

    @Override
    protected void guardarTodos(List<Cliente> registros) throws Exception {
        ArchivoDatos.guardarJSON(nombreArchivo, registros);
    }
}
