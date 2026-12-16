package Atg.infraestructura;

// Importaciones
import java.util.List;
import Atg.dominio.Cliente;

public interface ClienteRepositorio {

    // Metodos
    List<Cliente> getAll() throws Exception;
}