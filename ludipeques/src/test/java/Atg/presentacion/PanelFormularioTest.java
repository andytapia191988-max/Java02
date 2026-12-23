package Atg.presentacion;

import Atg.aplicacion.RegistroGestion;
import Atg.infraestructura.ProductoRepositorioTXT;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.io.TempDir;
import Atg.dominio.Producto;

import java.awt.Component;
import java.awt.Container;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PanelFormularioTest {

    @TempDir
    Path temporal;

    private <T extends Component> List<T> buscar(Component componente, Class<T> tipo) {
        List<T> lista = new ArrayList<>();
        if (tipo.isInstance(componente)) lista.add(tipo.cast(componente));
        if (componente instanceof Container contenedor) {
            for (Component hijo : contenedor.getComponents()) lista.addAll(buscar(hijo, tipo));
        }
        return lista;
    }

    @Test
    void formularioMuestraDatosYAgregaUnRegistro() throws Exception {
        Path archivo = temporal.resolve("datos.txt");
        Files.writeString(archivo, "Piscina;Detalle;10.00;3");
        var repo = new ProductoRepositorioTXT(archivo.toString());
        RegistroGestion<Producto> registro = new RegistroGestion<>(repo, Producto::getIdProducto);
        SwingUtilities.invokeAndWait(() -> {
            var panel = new PanelFormulario<>("producto",
                new String[] {"ID", "Nombre", "Descripcion", "Precio", "Cantidad"},
                registro,
                v -> new Producto(Integer.parseInt(v[0]), v[1], v[2], new BigDecimal(v[3]), Integer.parseInt(v[4])),
                p -> new Object[] {p.getIdProducto(), p.getNombre(), p.getDescripcion(),
                    p.getPrecio().toPlainString(), p.getCantidad()});

            JTable tabla = buscar(panel, JTable.class).get(0);
            var campos = buscar(panel, JTextField.class);
            var botones = buscar(panel, JButton.class);
            assertEquals(1, tabla.getRowCount());
            assertEquals("2", campos.get(0).getText());
            assertFalse(tabla.isCellEditable(0, 1));

            var acciones = botones.stream().filter(b -> b.getText() != null && !b.getText().isBlank()).toList();
            assertEquals(2, acciones.size());
            assertTrue(acciones.stream().filter(b -> b.getText().equals("Grabar")).findFirst().orElseThrow().isEnabled());
            assertFalse(acciones.stream().filter(b -> b.getText().equals("Borrar")).findFirst().orElseThrow().isEnabled());
            tabla.setRowSelectionInterval(0, 0);
            assertEquals("Piscina", campos.get(1).getText());

            campos.get(0).setText("2");
            campos.get(1).setText("Viga");
            campos.get(2).setText("Kit");
            campos.get(3).setText("25.00");
            campos.get(4).setText("5");
            botones.stream().filter(b -> b.getText().equals("Grabar")).findFirst().orElseThrow().doClick();
            assertEquals(2, tabla.getRowCount());
            assertEquals("Viga", registro.consultar(2).orElseThrow().getNombre());
        });
        assertEquals(2, repo.getAll().size());
        assertEquals("Viga", repo.getAll().get(1).getNombre());
    }
}
