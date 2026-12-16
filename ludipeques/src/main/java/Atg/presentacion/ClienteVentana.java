package Atg.presentacion;

// Importaciones
import java.util.List;
import Atg.dominio.Cliente;

public class ClienteVentana {

    // Atributos
    private VentanaTabla ventana;

    // Constructor
    public ClienteVentana(String titulo, int ancho, int alto) {
        this.ventana = new VentanaTabla(titulo, ancho, alto);
    }

    // Metodos
    public void show(List<Cliente> lista) {

        // Configuracion de las columnas
        String[] columnas = {
            "ID",
            "Cedula",
            "Nombre",
            "Telefono",
            "Email",
            "Direccion"
        };

        // Presentacion de los clientes
        ventana.show(columnas, lista, cliente -> new Object[] {
            cliente.getIdCliente(),
            cliente.getCedula(),
            cliente.getNombre(),
            cliente.getTelefono(),
            cliente.getEmail(),
            cliente.getDireccion()
        });
    }
}

