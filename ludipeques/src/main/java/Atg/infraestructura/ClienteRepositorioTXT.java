package Atg.infraestructura;

// Importaciones
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import Atg.dominio.Cliente;

public class ClienteRepositorioTXT extends RepositorioArchivo<Cliente> implements ClienteRepositorio {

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

            if (fila.isBlank()) continue;
            String[] campos = fila.split(";", -1);
            if (campos.length != 6) {
                throw new IllegalArgumentException("Fila de cliente no valida.");
            }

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

    @Override
    protected void guardarTodos(List<Cliente> registros) throws Exception {
        List<String> filas = new ArrayList<>();
        for (Cliente cliente : registros) {
            filas.add(ArchivoDatos.filaTXT(
                String.valueOf(cliente.getIdCliente()), cliente.getCedula(),
                cliente.getNombre(), cliente.getTelefono(), cliente.getEmail(),
                cliente.getDireccion()
            ));
        }
        ArchivoDatos.guardarTXT(nombreArchivo, filas);
    }
}
