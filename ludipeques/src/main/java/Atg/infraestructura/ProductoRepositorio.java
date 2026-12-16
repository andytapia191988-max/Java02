package Atg.infraestructura;

import java.util.List;
import Atg.dominio.Producto;

public interface ProductoRepositorio {

    List<Producto> getAll() throws Exception;
}