package Atg.presentacion;

import Atg.aplicacion.RegistroTemporal;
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
        SwingUtilities.invokeAndWait(() -> {
            RegistroTemporal<Producto> registro = new RegistroTemporal<>(
                List.of(new Producto(1, "Piscina", "Detalle", BigDecimal.TEN, 3)),
                Producto::getIdProducto);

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

            campos.get(0).setText("1");
            botones.stream().filter(b -> b.getText().equals("Consultar")).findFirst().orElseThrow().doClick();
            assertEquals("Piscina", campos.get(1).getText());

            botones.stream().filter(b -> b.getText().equals("Nuevo")).findFirst().orElseThrow().doClick();
            campos.get(1).setText("Viga");
            campos.get(2).setText("Kit");
            campos.get(3).setText("25.00");
            campos.get(4).setText("5");
            botones.stream().filter(b -> b.getText().equals("Grabar")).findFirst().orElseThrow().doClick();
            assertEquals(2, tabla.getRowCount());
            assertEquals("Viga", registro.consultar(2).orElseThrow().getNombre());
        });
    }
}
