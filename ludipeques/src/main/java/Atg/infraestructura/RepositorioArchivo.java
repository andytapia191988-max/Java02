package Atg.infraestructura;

import java.util.ArrayList;
import java.util.List;

/** Insercion en los archivos TXT y JSON. */
abstract class RepositorioArchivo<T> implements Repositorio<T> {
    @Override
    public void insertar(T registro) throws Exception {
        List<T> lista = new ArrayList<>(getAll());
        lista.add(registro);
        guardarTodos(lista);
    }

    protected abstract void guardarTodos(List<T> registros) throws Exception;
}