package Atg.aplicacion;

import Atg.infraestructura.Repositorio;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.ToIntFunction;

/** Consulta y actualiza registros a traves de un repositorio. */
public class RegistroGestion<T> {

    private final List<T> registros = new ArrayList<>();
    private final Repositorio<T> repositorio;
    private final ToIntFunction<T> obtenerId;
    private int ultimoId;

    public RegistroGestion(Repositorio<T> repositorio, ToIntFunction<T> obtenerId) throws Exception {
        this.repositorio = repositorio;
        this.obtenerId = obtenerId;
        for (T registro : repositorio.getAll()) {
            int id = obtenerId.applyAsInt(registro);
            if (id <= 0 || consultar(id).isPresent()) {
                throw new IllegalArgumentException("ID inicial no valido o repetido: " + id);
            }
            registros.add(registro);
            ultimoId = Math.max(ultimoId, id);
        }
    }

    public List<T> getAll() {
        return List.copyOf(registros);
    }

    public Optional<T> consultar(int id) {
        return registros.stream()
            .filter(registro -> obtenerId.applyAsInt(registro) == id)
            .findFirst();
    }

    public int siguienteId() {
        return Math.incrementExact(ultimoId);
    }

    public void grabar(T registro) {
        int id = obtenerId.applyAsInt(registro);
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        if (consultar(id).isPresent()) throw new IllegalArgumentException("El ID ya existe: " + id);
        try {
            repositorio.insertar(registro);
        } catch (IllegalArgumentException error) {
            throw error;
        } catch (Exception error) {
            throw new IllegalStateException("No se pudo guardar el registro: " + error.getMessage(), error);
        }
        // Actualizar la tabla solo despues de grabar correctamente.
        registros.add(registro);
        ultimoId = Math.max(ultimoId, id);
    }

    public String origen() {
        return repositorio.origen();
    }
}