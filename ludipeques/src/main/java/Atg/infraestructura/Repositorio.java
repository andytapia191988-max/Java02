package Atg.infraestructura;

import java.util.List;

public interface Repositorio<T> {
    List<T> getAll() throws Exception;
    void insertar(T registro) throws Exception;
    default String origen() { return "Archivo de datos"; }
}