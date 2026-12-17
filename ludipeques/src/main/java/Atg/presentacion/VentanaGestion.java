package Atg.presentacion;

import Atg.dominio.Cliente;
import Atg.dominio.Producto;

import java.awt.Dimension;
import Atg.aplicacion.RegistroGestion;
import java.util.function.Consumer;
import javax.swing.*;

public class VentanaGestion {

    public void mostrar(RegistroGestion<Producto> productos, RegistroGestion<Cliente> clientes) {
        abrir(pestanas -> {
            pestanas.addTab("Productos", new ProductoFormulario().crear(productos));
            pestanas.addTab("Clientes", new ClienteFormulario().crear(clientes));
        });
    }

    public void mostrarProductos(RegistroGestion<Producto> productos) {
        abrir(pestanas -> pestanas.addTab("Productos", new ProductoFormulario().crear(productos)));
    }

    public void mostrarClientes(RegistroGestion<Cliente> clientes) {
        abrir(pestanas -> pestanas.addTab("Clientes", new ClienteFormulario().crear(clientes)));
    }

    private void abrir(Consumer<JTabbedPane> configurar) {
        SwingUtilities.invokeLater(() -> {
            JTabbedPane pestanas = new JTabbedPane();
            configurar.accept(pestanas);

            JFrame ventana = new JFrame("LudiPeques - Gestion");
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.setContentPane(pestanas);
            ventana.setMinimumSize(new Dimension(920, 460));
            ventana.setSize(1220, 570);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
