package Atg.infraestructura;

import Atg.dominio.Configuracion;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionRepositorio {

    public Configuracion leer(String archivo) throws Exception {
        JsonObject datos = JsonParser.parseString(Files.readString(Path.of(archivo))).getAsJsonObject();
        String tipoSalida = texto(datos, "tipoSalida");
        String canalSalida = texto(datos, "canalSalida");
        if (tipoSalida != null && canalSalida != null
                && !tipoSalida.trim().equalsIgnoreCase(canalSalida.trim())) {
            throw new IllegalArgumentException("tipoSalida y canalSalida no coinciden.");
        }
        return new Configuracion(
            texto(datos, "nombreArchivo"),
            texto(datos, "tipoArchivo"),
            tipoSalida != null ? tipoSalida : canalSalida,
            texto(datos, "plantillaHTML")
        );
    }

    private String texto(JsonObject datos, String clave) {
        if (!datos.has(clave) || datos.get(clave).isJsonNull()) return null;
        if (!datos.get(clave).isJsonPrimitive() || !datos.getAsJsonPrimitive(clave).isString()) {
            throw new IllegalArgumentException(clave + " debe ser texto en la configuracion.");
        }
        return datos.get(clave).getAsString();
    }
}
