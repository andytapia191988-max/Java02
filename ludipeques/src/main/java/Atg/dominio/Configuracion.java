package Atg.dominio;

public class Configuracion {

    private final String nombreArchivo;
    private final String tipoArchivo;
    private final String tipoSalida;
    private final String plantillaHTML;

    public Configuracion(String nombreArchivo, String tipoArchivo, String tipoSalida) {
        this(nombreArchivo, tipoArchivo, tipoSalida, null);
    }

    public Configuracion(String nombreArchivo, String tipoArchivo,
                         String tipoSalida, String plantillaHTML) {
        this.nombreArchivo = nombreArchivo;
        this.tipoArchivo = tipoArchivo;
        this.tipoSalida = tipoSalida;
        this.plantillaHTML = plantillaHTML;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public String getTipoSalida() {
        return tipoSalida;
    }

    // Compatibilidad con la configuracion anterior.
    public String getCanalSalida() {
        return getTipoSalida();
    }

    public String getPlantillaHTML() {
        return plantillaHTML;
    }
}
