package Atg.infraestructura;

import Atg.dominio.Configuracion;

public class ProductoRepositorioFabrica {

    public static ProductoRepositorio crear(String nombreArchivo, String tipoArchivo) {
        return crear(nombreArchivo, tipoArchivo, null);
    }

    public static ProductoRepositorio crear(String nombreArchivo, String tipoEntrada,
                                             Configuracion config) {
        return switch (tipoEntrada) {
            case "TXT" -> new ProductoRepositorioTXT(nombreArchivo);
            case "JSON" -> new ProductoRepositorioJSON(nombreArchivo);
            case "DB" -> new ProductoRepositorioDB(new ConexionDB(config));
            default -> throw new IllegalArgumentException("Tipo de entrada no contemplado: " + tipoEntrada);
        };
    }
}
