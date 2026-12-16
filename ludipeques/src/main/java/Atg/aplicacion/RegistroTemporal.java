package Atg.aplicacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.ToIntFunction;

/**
 * Gestiona los registros durante la sesion, sin escribir los archivos.
 */
public class RegistroTemporal<T> {

    private final List<T> registros;
    private final ToIntFunction<T> obtenerId;
    private int ultimoId;

    public RegistroTemporal(List<T> registros, ToIntFunction<T> obtenerId) {
        this.registros = new ArrayList<>();
        this.obtenerId = obtenerId;

        for (T registro : registros) {
            int id = obtenerId.applyAsInt(registro);
            if (id <= 0 || consultar(id).isPresent()) {
                throw new IllegalArgumentException("ID inicial no valido o repetido: " + id);
            }
            this.registros.add(registro);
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
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        }

        for (int i = 0; i < registros.size(); i++) {
            if (obtenerId.applyAsInt(registros.get(i)) == id) {
                registros.set(i, registro);
                return;
            }
        }

        registros.add(registro);
        ultimoId = Math.max(ultimoId, id);
    }

    public boolean borrar(int id) {
        return registros.removeIf(registro -> obtenerId.applyAsInt(registro) == id);
    }
}
