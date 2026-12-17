package Atg.presentacion;

import Atg.dominio.Cliente;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class ClienteHTML {

    public Path show(List<Cliente> lista, Path plantilla) throws IOException {
        TablaHTML tabla = new TablaHTML(plantilla, Path.of("salidas", "clientes.html"));
        return tabla.show("LudiPeques - Clientes", ClienteTabla.columnas(), lista,
            ClienteTabla::fila);
    }
}
