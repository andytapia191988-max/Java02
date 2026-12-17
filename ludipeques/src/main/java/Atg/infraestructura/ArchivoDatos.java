package Atg.infraestructura;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

/** Comparte la escritura de archivos y evita sobrescrituras parciales. */
public final class ArchivoDatos {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private ArchivoDatos() {}

    public static void guardarJSON(String nombreArchivo, List<?> registros) throws Exception {
        escribir(nombreArchivo, GSON.toJson(registros) + System.lineSeparator());
    }

    public static void guardarTXT(String nombreArchivo, List<String> filas) throws Exception {
        escribir(nombreArchivo, String.join(System.lineSeparator(), filas));
    }

    public static String filaTXT(String... campos) {
        for (String campo : campos) {
            if (campo == null || campo.contains(";") || campo.contains("\n") || campo.contains("\r")) {
                throw new IllegalArgumentException("Los campos TXT no admiten punto y coma ni saltos de linea.");
            }
        }
        return String.join(";", campos);
    }

    private static void escribir(String nombreArchivo, String contenido) throws Exception {
        Path destino = Path.of(nombreArchivo).toAbsolutePath();
        Path temporal = Files.createTempFile(destino.getParent(), ".ludipeques-", ".tmp");

        try {
            Files.writeString(temporal, contenido, StandardCharsets.UTF_8);
            try {
                Files.move(temporal, destino, StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException error) {
                Files.move(temporal, destino, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporal);
        }
    }
}
