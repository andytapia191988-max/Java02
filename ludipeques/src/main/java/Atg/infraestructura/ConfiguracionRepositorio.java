package Atg.infraestructura;

import Atg.dominio.Configuracion;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionRepositorio {

    public Configuracion leer(String archivo) throws Exception {
        JsonObject datos = JsonParser.parseString(Files.readString(Path.of(archivo))).getAsJsonObject();
        String tipoEntrada = compatible(datos, "tipoEntrada", "tipoArchivo");
        String tipoSalida = compatible(datos, "tipoSalida", "canalSalida");
        return new Configuracion(
            texto(datos, "nombreArchivo"),
            tipoEntrada,
            tipoSalida,
            texto(datos, "plantillaHTML"),
            texto(datos, "DBUrl"),
            texto(datos, "DBUser"),
            texto(datos, "DBPassword")
        );
    }

    private String compatible(JsonObject datos, String actual, String anterior) {
        String nuevo = texto(datos, actual);
        String previo = texto(datos, anterior);
        if (nuevo != null && previo != null && !nuevo.trim().equalsIgnoreCase(previo.trim())) {
            throw new IllegalArgumentException(actual + " y " + anterior + " no coinciden.");
        }
        return nuevo != null ? nuevo : previo;
    }

    private String texto(JsonObject datos, String clave) {
        if (!datos.has(clave) || datos.get(clave).isJsonNull()) return null;
        if (!datos.get(clave).isJsonPrimitive() || !datos.getAsJsonPrimitive(clave).isString()) {
            throw new IllegalArgumentException(clave + " debe ser texto en la configuracion.");
        }
        return datos.get(clave).getAsString();
    }
}
