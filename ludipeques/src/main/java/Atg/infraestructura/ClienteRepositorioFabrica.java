package Atg.infraestructura;

import Atg.dominio.Configuracion;

public class ClienteRepositorioFabrica {

    public static ClienteRepositorio crear(String nombreArchivo, String tipoArchivo) {
        return crear(nombreArchivo, tipoArchivo, null);
    }

    public static ClienteRepositorio crear(String nombreArchivo, String tipoEntrada,
                                            Configuracion config) {
        return switch (tipoEntrada) {
            case "TXT" -> new ClienteRepositorioTXT(nombreArchivo);
            case "JSON" -> new ClienteRepositorioJSON(nombreArchivo);
            case "DB" -> new ClienteRepositorioDB(new ConexionDB(config));
            default -> throw new IllegalArgumentException("Tipo de entrada no contemplado: " + tipoEntrada);
        };
    }
}
