package Atg;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class ConfiguracionTest {

    @TempDir
    Path temporal;

    @Test
    void admiteEntradaDBYSeleccionaLosRepositorios() throws Exception {
        Path archivo = temporal.resolve("config-db.json");
        Files.writeString(archivo, """
            {"tipoEntrada":"DB","tipoSalida":"VENTANA",
             "DBUrl":"jdbc:mysql://localhost:3308/ludipequesdb",
             "DBUser":"prueba","DBPassword":"prueba"}
            """);
        var config = App.argumentos(new String[] {"--config", archivo.toString()});
        assertEquals("DB", config.getTipoEntrada());
        assertEquals("VENTANA", config.getTipoSalida());
        assertEquals("jdbc:mysql://localhost:3308/ludipequesdb", config.getDBUrl());
        assertInstanceOf(Atg.infraestructura.ProductoRepositorioDB.class,
            Atg.infraestructura.ProductoRepositorioFabrica.crear(null, "DB", config));
        assertInstanceOf(Atg.infraestructura.ClienteRepositorioDB.class,
            Atg.infraestructura.ClienteRepositorioFabrica.crear(null, "DB", config));
        assertThrows(IllegalArgumentException.class,
            () -> Atg.infraestructura.ProductoRepositorioFabrica.crear(null, "DB"));
        Files.writeString(archivo, """
            {"tipoEntrada":"DB","tipoArchivo":"TXT"}
            """);
        assertThrows(IllegalArgumentException.class,
            () -> App.argumentos(new String[] {"--config", archivo.toString()}));
    }

    @Test
    void conservaArgumentosAnterioresYConfiguracionOpcional() throws Exception {
        var anterior = App.argumentos(new String[] {"datos.txt", "VENTANA"});
        assertEquals("datos.txt", anterior.getNombreArchivo());
        assertEquals("TXT", anterior.getTipoArchivo());
        assertEquals("VENTANA", anterior.getCanalSalida());
        var sinConfig = App.argumentos(new String[] {"GESTION", "JSON"});
        assertNull(sinConfig.getNombreArchivo());
        assertEquals("FORMULARIO", sinConfig.getCanalSalida());
        var porDefecto = App.argumentos(new String[0]);
        assertEquals("JSON", porDefecto.getTipoArchivo());
    }

    @Test
    void admiteTipoSalidaYPlantillaHTML() throws Exception {
        Path archivo = temporal.resolve("config.json");
        Files.writeString(archivo, """
            {"nombreArchivo":"datos/datos.txt","tipoArchivo":"TXT",
             "tipoSalida":"HTML","plantillaHTML":"formatos/plantillaHTML.txt"}
            """);
        var config = App.argumentos(new String[] {"--config", archivo.toString()});
        assertEquals("datos/datos.txt", config.getNombreArchivo());
        assertEquals("HTML", config.getTipoSalida());
        assertEquals("formatos/plantillaHTML.txt", config.getPlantillaHTML());
        var directo = App.argumentos(new String[] {"HTML", "JSON"});
        assertEquals("HTML", directo.getTipoSalida());
        assertNull(directo.getNombreArchivo());
        Files.writeString(archivo, """
            {"tipoSalida":"HTML","canalSalida":"CONSOLA"}
            """);
        assertThrows(IllegalArgumentException.class,
            () -> App.argumentos(new String[] {"--config", archivo.toString()}));
    }

    @Test
    void leeArchivoConfigDeFormaOpcional() throws Exception {
        Path archivo = temporal.resolve("config.json");
        Files.writeString(archivo, """
            {"nombreArchivo":"datos.json","tipoArchivo":"JSON","canalSalida":"CONSOLA"}
            """);
        var config = App.argumentos(new String[] {"--config", archivo.toString()});
        assertEquals("datos.json", config.getNombreArchivo());
        assertEquals("CONSOLA", config.getCanalSalida());
        Files.writeString(archivo, "{\"tipoArchivo\":\"TXT\",\"canalSalida\":\"FORMULARIO\"}");
        config = App.argumentos(new String[] {"--config", archivo.toString()});
        assertNull(config.getNombreArchivo());
        assertEquals("TXT", config.getTipoArchivo());
        assertThrows(IllegalArgumentException.class, () -> {
            Files.writeString(archivo, "{\"tipoArchivo\":12}");
            App.argumentos(new String[] {"--config", archivo.toString()});
        });
    }
}
