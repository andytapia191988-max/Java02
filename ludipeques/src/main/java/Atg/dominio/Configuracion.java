package Atg.dominio;

public class Configuracion {

    private final String nombreArchivo;
    private final String tipoArchivo;
    private final String tipoSalida;
    private final String plantillaHTML;
    private final String DBUrl;
    private final String DBUser;
    private final String DBPassword;

    public Configuracion(String nombreArchivo, String tipoArchivo, String tipoSalida) {
        this(nombreArchivo, tipoArchivo, tipoSalida, null);
    }

    public Configuracion(String nombreArchivo, String tipoArchivo,
                         String tipoSalida, String plantillaHTML) {
        this(nombreArchivo, tipoArchivo, tipoSalida, plantillaHTML, null, null, null);
    }

    public Configuracion(String nombreArchivo, String tipoEntrada,
                         String tipoSalida, String plantillaHTML,
                         String DBUrl, String DBUser, String DBPassword) {
        this.nombreArchivo = nombreArchivo;
        this.tipoArchivo = tipoEntrada;
        this.tipoSalida = tipoSalida;
        this.plantillaHTML = plantillaHTML;
        this.DBUrl = DBUrl;
        this.DBUser = DBUser;
        this.DBPassword = DBPassword;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public String getTipoEntrada() {
        return getTipoArchivo();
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

    public String getDBUrl() {
        return DBUrl;
    }

    public String getDBUser() {
        return DBUser;
    }

    public String getDBPassword() {
        return DBPassword;
    }
}
