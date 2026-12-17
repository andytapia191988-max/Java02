package Atg.aplicacion;

import Atg.dominio.Producto;
import Atg.dominio.Cliente;
import Atg.infraestructura.ProductoRepositorioFabrica;
import Atg.infraestructura.ClienteRepositorioFabrica;
import Atg.infraestructura.Repositorio;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class RegistroGestionTest {

    @TempDir
    Path temporal;

    private Producto producto(int id, String nombre) {
        return new Producto(id, nombre, "Descripcion", new BigDecimal("12.50"), 2);
    }

    @Test
    void guardaActualizaYBorraProductosEnAmbosFormatos() throws Exception {
        for (String formato : List.of("TXT", "JSON")) {
            Path origen = Path.of("src/test/resources/datos/datos." + formato.toLowerCase(java.util.Locale.ROOT));
            Path copia = temporal.resolve(origen.getFileName());
            String contenidoInicial = Files.readString(origen);
            Files.copy(origen, copia);

            var repo = ProductoRepositorioFabrica.crear(copia.toString(), formato);
            var gestion = new RegistroGestion<>(repo, Producto::getIdProducto);
            assertEquals(5, gestion.getAll().size());
            assertEquals(6, gestion.siguienteId());

            gestion.grabar(producto(6, "Colchoneta"));
            var reabierto = new RegistroGestion<>(repo, Producto::getIdProducto);
            assertEquals("Colchoneta", reabierto.consultar(6).orElseThrow().getNombre());
            reabierto.grabar(producto(6, "Viga"));
            assertEquals("Viga", repo.getAll().get(5).getNombre());
            assertTrue(reabierto.borrar(1));

            var finalizado = new RegistroGestion<>(repo, Producto::getIdProducto);
            assertTrue(finalizado.consultar(1).isEmpty());
            assertEquals("Piscina redonda", finalizado.consultar(2).orElseThrow().getNombre());
            assertEquals("Viga", finalizado.consultar(6).orElseThrow().getNombre());
            assertEquals(5, finalizado.getAll().size());
            assertEquals(contenidoInicial, Files.readString(origen));
        }
    }

    @Test
    void conservaIdentificadoresYDatosDeClientesEnAmbosFormatos() throws Exception {
        for (String formato : List.of("TXT", "JSON")) {
            Path origen = Path.of("src/test/resources/datos/clientes." + formato.toLowerCase(java.util.Locale.ROOT));
            Path copia = temporal.resolve(origen.getFileName());
            Files.copy(origen, copia);
            var repo = ClienteRepositorioFabrica.crear(copia.toString(), formato);
            var gestion = new RegistroGestion<>(repo, Cliente::getIdCliente);
            Cliente cliente = new Cliente(11, "0000000011", "Cliente Prueba", "0900000011",
                "prueba@example.com", "Quito");
            gestion.grabar(cliente);
            var reabierto = new RegistroGestion<>(repo, Cliente::getIdCliente);
            assertEquals(11, reabierto.getAll().size());
            assertEquals("0000000011", reabierto.consultar(11).orElseThrow().getCedula());
            assertEquals("0900000011", reabierto.consultar(11).orElseThrow().getTelefono());
            assertTrue(reabierto.borrar(11));
            assertEquals(10, repo.getAll().size());
        }
    }

    @Test
    void conservaTablaSiFallaElGuardado() throws Exception {
        Repositorio<Producto> repo = new Repositorio<>() {
            public List<Producto> getAll() { return List.of(producto(1, "A")); }
            public void guardarTodos(List<Producto> registros) throws IOException {
                throw new IOException("Fallo de escritura simulado");
            }
        };

        var gestion = new RegistroGestion<>(repo, Producto::getIdProducto);
        assertThrows(IllegalStateException.class, () -> gestion.grabar(producto(2, "B")));
        assertEquals(1, gestion.getAll().size());
        assertEquals("A", gestion.consultar(1).orElseThrow().getNombre());
        assertThrows(IllegalStateException.class, () -> gestion.borrar(1));
        assertEquals(1, gestion.getAll().size());
    }

    @Test
    void rechazaSeparadorTxtSinModificarArchivo() throws Exception {
        Path copia = temporal.resolve("datos.txt");
        Files.copy(Path.of("src/test/resources/datos/datos.txt"), copia);
        String antes = Files.readString(copia);
        var repo = ProductoRepositorioFabrica.crear(copia.toString(), "TXT");
        var gestion = new RegistroGestion<>(repo, Producto::getIdProducto);
        assertThrows(IllegalArgumentException.class, () -> gestion.grabar(producto(6, "A;B")));
        assertEquals(antes, Files.readString(copia));
        assertEquals(5, gestion.getAll().size());
    }
}
