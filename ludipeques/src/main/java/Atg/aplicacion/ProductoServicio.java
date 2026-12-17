package Atg.aplicacion;

import java.util.List;
import Atg.dominio.Producto;
import Atg.infraestructura.ProductoRepositorio;

public class ProductoServicio {

    // Atributos
    private ProductoRepositorio repositorio;

    // Constructor
    public ProductoServicio(ProductoRepositorio repositorio){

        this.repositorio = repositorio;
    }

    // Metodos
    public List<Producto> getAll() throws Exception {

        return repositorio.getAll();
    }

    public RegistroGestion<Producto> gestionar() throws Exception {
        return new RegistroGestion<>(repositorio, Producto::getIdProducto);
    }
}
