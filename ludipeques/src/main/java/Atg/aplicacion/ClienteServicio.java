package Atg.aplicacion;

// Importaciones
import java.util.List;

import Atg.dominio.Cliente;
import Atg.infraestructura.ClienteRepositorio;

public class ClienteServicio {

    // Atributos
    private ClienteRepositorio repositorio;

    // Constructor
    public ClienteServicio(ClienteRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    // Metodos
    public List<Cliente> getAll() throws Exception {
        return repositorio.getAll();
    }

    public RegistroGestion<Cliente> gestionar() throws Exception {
        return new RegistroGestion<>(repositorio, Cliente::getIdCliente);
    }
}
