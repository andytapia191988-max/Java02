package Atg.dominio;

public class Configuracion {

    private final String nombreArchivo;
    private final String tipoArchivo;
    private final String canalSalida;

    public Configuracion(String nombreArchivo, String tipoArchivo, String canalSalida) {
        this.nombreArchivo = nombreArchivo;
        this.tipoArchivo = tipoArchivo;
        this.canalSalida = canalSalida;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public String getCanalSalida() {
        return canalSalida;
    }
}
