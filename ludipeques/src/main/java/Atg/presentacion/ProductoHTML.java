package Atg.presentacion;

import Atg.dominio.Producto;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class ProductoHTML {

    public Path show(List<Producto> lista, Path plantilla) throws IOException {
        TablaHTML tabla = new TablaHTML(plantilla, Path.of("salidas", "productos.html"));
        return tabla.show("LudiPeques - Productos", ProductoTabla.columnas(), lista,
            ProductoTabla::fila);
    }
}
