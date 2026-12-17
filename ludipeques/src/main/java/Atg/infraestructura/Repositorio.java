package Atg.infraestructura;

import java.util.List;

public interface Repositorio<T> {
    List<T> getAll() throws Exception;
    void guardarTodos(List<T> registros) throws Exception;
}
