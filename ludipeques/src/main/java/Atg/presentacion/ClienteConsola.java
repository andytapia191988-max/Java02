package Atg.presentacion;

// Importaciones
import java.util.List;
import Atg.dominio.Cliente;

public class ClienteConsola {

    // Metodos
    public void show(List<Cliente> lista) {

        System.out.println("Lista de clientes de LudiPeques");

        for (Cliente cliente : lista) {
            System.out.println(
                cliente.getIdCliente() + ") " +
                cliente.getNombre() +
                " | Cedula: " + cliente.getCedula() +
                " | Telefono: " + cliente.getTelefono() +
                " | Email: " + cliente.getEmail() +
                " | Direccion: " + cliente.getDireccion()
            );
        }

        System.out.println("Total de clientes: " + lista.size());
    }
}