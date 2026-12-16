package Atg.dominio;

public class Configuracion {

    // Atributos
    private String nombreArchivo;
    private String tipoArchivo;

    // Constructor
    public Configuracion(String nombreArchivo, String tipoArchivo){

        this.nombreArchivo = nombreArchivo;
        this.tipoArchivo = tipoArchivo;
    }

    // Metodos
    public String getNombreArchivo(){
        return nombreArchivo;
    }

    public String getTipoArchivo(){
        return tipoArchivo;
    }
}