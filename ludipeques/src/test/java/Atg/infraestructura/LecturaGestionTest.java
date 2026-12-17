package Atg.infraestructura;

import Atg.aplicacion.ProductoServicio;
import Atg.aplicacion.ClienteServicio;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LecturaGestionTest {

    @Test
    void cargaLasDosEntidadesDesdeTxtYJson() throws Exception {
        for (String formato : new String[] {"TXT", "JSON"}) {
            String extension = formato.toLowerCase(java.util.Locale.ROOT);
            var productos = new ProductoServicio(
                ProductoRepositorioFabrica.crear("src/test/resources/datos/datos." + extension, formato)).getAll();
            var clientes = new ClienteServicio(
                ClienteRepositorioFabrica.crear("src/test/resources/datos/clientes." + extension, formato)).getAll();
            assertEquals(5, productos.size());
            assertEquals(10, clientes.size());
            assertEquals("0000000001", clientes.get(0).getCedula());
        }
    }
}
