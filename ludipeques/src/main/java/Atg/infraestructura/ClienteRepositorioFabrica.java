package Atg.infraestructura;

public class ClienteRepositorioFabrica {

    // Metodos
    public static ClienteRepositorio crear(
        String nombreArchivo,
        String tipoArchivo)
    {
        return switch (tipoArchivo) {

            case "TXT" ->
                new ClienteRepositorioTXT(nombreArchivo);

            case "JSON" ->
                new ClienteRepositorioJSON(nombreArchivo);

            default ->
                throw new IllegalArgumentException(
                    "Tipo de archivo no contemplado: " + tipoArchivo
                );
        };
    }
}