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

        ventana.show(ClienteTabla.columnas(), lista, ClienteTabla::fila);
    }
}
