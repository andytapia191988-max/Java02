package Atg.presentacion;

import Atg.dominio.Cliente;
import Atg.dominio.Producto;
import Atg.aplicacion.RegistroGestion;
import Atg.infraestructura.ProductoRepositorioFabrica;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class TablaHTMLTest {

    @TempDir
    Path temporal;

    private final Path plantilla = Path.of("formatos", "plantillaHTML.txt");

    @Test
    void exportaProductoGuardadoYEscapaContenidoHTML() throws Exception {
        Path datos = temporal.resolve("datos.json");
        Files.copy(Path.of("src/test/resources/datos/datos.json"), datos);
        var repo = ProductoRepositorioFabrica.crear(datos.toString(), "JSON");
        var gestion = new RegistroGestion<>(repo, Producto::getIdProducto);
        gestion.grabar(new Producto(6, "Kit & juego", "<script> {{TOTAL}}", new BigDecimal("85.00"), 3));

        Path salida = new TablaHTML(plantilla, temporal.resolve("productos.html"))
            .show("LudiPeques - Productos", ProductoTabla.columnas(), repo.getAll(), ProductoTabla::fila);
        String html = Files.readString(salida);
        assertTrue(html.contains("Total de registros: 6"));
        assertTrue(html.contains("Kit &amp; juego"));
        assertTrue(html.contains("&lt;script&gt; {{TOTAL}}"));
        assertFalse(html.contains("<script>"));
        assertTrue(html.contains("<td>85.00</td>"));
        assertEquals(6, html.split("<tr>", -1).length - 2);
    }

    @Test
    void exportaClientesSinPerderCerosNiAcentos() throws Exception {
        Cliente cliente = new Cliente(1, "0000000001", "María", "0900000001",
            "maria@example.com", "Quito");
        Path salida = new TablaHTML(plantilla, temporal.resolve("clientes.html"))
            .show("LudiPeques - Clientes", ClienteTabla.columnas(), List.of(cliente), ClienteTabla::fila);
        String html = Files.readString(salida);
        assertTrue(html.contains("<td>0000000001</td>"));
        assertTrue(html.contains("<td>0900000001</td>"));
        assertTrue(html.contains("<td>María</td>"));
        assertTrue(html.contains("Total de registros: 1"));
    }

    @Test
    void rechazaPlantillaIncompletaSinCrearSalida() throws Exception {
        Path incompleta = temporal.resolve("incompleta.txt");
        Path salida = temporal.resolve("reporte.html");
        Files.writeString(incompleta, "<h1>{{TITULO}}</h1>");
        var tabla = new TablaHTML(incompleta, salida);
        assertThrows(IllegalArgumentException.class, () -> tabla.show(
            "Productos", ProductoTabla.columnas(), List.<Producto>of(), ProductoTabla::fila));
        assertFalse(Files.exists(salida));
    }
}
