package Atg.presentacion;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Genera una tabla HTML a partir de una plantilla externa y una lista. */
public class TablaHTML {

    private final Path plantilla;
    private final Path destino;

    public TablaHTML(Path plantilla, Path destino) {
        this.plantilla = plantilla;
        this.destino = destino;
    }

    public <T> Path show(String titulo, String[] columnas, List<T> lista,
                         Function<T, Object[]> convertir) throws IOException {
        String formato = Files.readString(plantilla, StandardCharsets.UTF_8);
        StringBuilder cabeceras = new StringBuilder();
        StringBuilder filas = new StringBuilder();

        for (String columna : columnas) {
            cabeceras.append("<th scope=\"col\">").append(escapar(columna)).append("</th>");
        }

        for (T elemento : lista) {
            Object[] valores = convertir.apply(elemento);
            if (valores.length != columnas.length) {
                throw new IllegalArgumentException("La fila no coincide con las columnas.");
            }
            filas.append("\n<tr>");
            for (Object valor : valores) {
                filas.append("<td>").append(escapar(valor)).append("</td>");
            }
            filas.append("</tr>");
        }

        String resultado = completar(formato, Map.of(
            "TITULO", escapar(titulo),
            "TOTAL", Integer.toString(lista.size()),
            "CABECERAS", cabeceras.toString(),
            "FILAS", filas.toString()
        ));

        Path salida = destino.toAbsolutePath().normalize();
        if (salida.equals(plantilla.toAbsolutePath().normalize())) {
            throw new IllegalArgumentException("La plantilla no puede ser el archivo de salida.");
        }
        Files.createDirectories(salida.getParent());
        Files.writeString(salida, resultado, StandardCharsets.UTF_8);
        return salida;
    }

    private String completar(String formato, Map<String, String> valores) {
        for (String clave : valores.keySet()) {
            if (!formato.contains("{{" + clave + "}}")) {
                throw new IllegalArgumentException("Falta el marcador {{" + clave + "}} en la plantilla.");
            }
        }
        // Una sola sustitucion para no interpretar los datos de un registro como marcadores.
        Matcher marcador = Pattern.compile("\\{\\{(TITULO|TOTAL|CABECERAS|FILAS)\\}\\}").matcher(formato);
        return marcador.replaceAll(m -> Matcher.quoteReplacement(valores.get(m.group(1))));
    }

    private String escapar(Object valor) {
        if (valor == null) return "";
        return valor.toString()
            .replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
            .replace("\"", "&quot;").replace("'", "&#39;");
    }
}
