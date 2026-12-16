package Atg.infraestructura;

public class ProductoRepositorioFabrica {

    public static ProductoRepositorio crear(
        String nombreArchivo, String tipoArchivo){

        if(tipoArchivo.equals("TXT")){

            return new ProductoRepositorioTXT(nombreArchivo);

        } else if(tipoArchivo.equals("JSON")){

            return new ProductoRepositorioJSON(nombreArchivo);
        }

        throw new IllegalArgumentException(
            "Tipo de archivo no permitido"
        );
    }
}