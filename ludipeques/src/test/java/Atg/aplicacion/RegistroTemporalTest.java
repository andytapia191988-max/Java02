package Atg.aplicacion;

import Atg.dominio.Producto;
import Atg.dominio.Cliente;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegistroTemporalTest {

    private Producto producto(int id, String nombre) {
        return new Producto(id, nombre, "Descripcion", new BigDecimal("12.50"), 2);
    }

    @Test
    void consultaGrabaActualizaYBorraSinModificarListaOriginal() {
        List<Producto> originales = new ArrayList<>(List.of(producto(1, "Piscina")));
        RegistroTemporal<Producto> registro =
            new RegistroTemporal<>(originales, Producto::getIdProducto);

        assertEquals("Piscina", registro.consultar(1).orElseThrow().getNombre());
        assertEquals(2, registro.siguienteId());
        registro.grabar(producto(2, "Colchoneta"));
        assertEquals(2, registro.getAll().size());
        registro.grabar(producto(2, "Viga"));
        assertEquals("Viga", registro.consultar(2).orElseThrow().getNombre());
        assertEquals(2, registro.getAll().size());
        assertTrue(registro.borrar(2));
        assertFalse(registro.borrar(2));
        assertTrue(registro.consultar(2).isEmpty());
        assertEquals(3, registro.siguienteId());
        assertEquals(1, originales.size());
    }

    @Test
    void conservaIdentificadoresTextualesDeCliente() {
        Cliente cliente = new Cliente(1, "0000000001", "Ana", "0900000001",
                "ana@example.com", "Quito");
        RegistroTemporal<Cliente> registro =
            new RegistroTemporal<>(List.of(cliente), Cliente::getIdCliente);
        assertEquals("0000000001", registro.consultar(1).orElseThrow().getCedula());
        assertEquals("0900000001", registro.consultar(1).orElseThrow().getTelefono());
    }

    @Test
    void rechazaIdsInvalidosORepetidosEnOrigen() {
        assertThrows(IllegalArgumentException.class, () -> new RegistroTemporal<>(
            List.of(producto(1, "A"), producto(1, "B")), Producto::getIdProducto));
        RegistroTemporal<Producto> registro =
            new RegistroTemporal<>(List.of(), Producto::getIdProducto);
        assertThrows(IllegalArgumentException.class, () -> registro.grabar(producto(0, "A")));
    }
}
