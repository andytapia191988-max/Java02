package Atg.infraestructura;

// Importaciones
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import Atg.dominio.Cliente;

public class ClienteRepositorioTXT implements ClienteRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    @Override
    public List<Cliente> getAll() throws Exception {

        List<Cliente> lista = new ArrayList<>();

        List<String> contenido =
            Files.readAllLines(Path.of(nombreArchivo));

        for (String fila : contenido) {

            String[] campos = fila.split(";", -1);

            Cliente cliente = new Cliente(
                Integer.parseInt(campos[0]),
                campos[1],
                campos[2],
                campos[3],
                campos[4],
                campos[5]
            );

            lista.add(cliente);
        }

        return lista;
    }
}