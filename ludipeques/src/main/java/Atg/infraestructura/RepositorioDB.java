package Atg.infraestructura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.ToIntFunction;

/** Comportamiento JDBC compartido por los repositorios de las entidades. */
abstract class RepositorioDB<T> implements Repositorio<T> {

    private final ConexionDB conexion;
    private final String tabla;
    private final String columnaId;
    private final String sqlGuardar;
    private final ToIntFunction<T> obtenerId;
    private Set<Integer> idsLeidos = new HashSet<>();

    protected RepositorioDB(ConexionDB conexion, String tabla, String columnaId,
                            String sqlGuardar, ToIntFunction<T> obtenerId) {
        this.conexion = conexion;
        this.tabla = tabla;
        this.columnaId = columnaId;
        this.sqlGuardar = sqlGuardar;
        this.obtenerId = obtenerId;
    }

    protected abstract T leerFila(ResultSet fila) throws SQLException;

    protected abstract void asignar(PreparedStatement sentencia, T registro) throws SQLException;

    @Override
    public List<T> getAll() throws SQLException {
        List<T> lista = new ArrayList<>();
        String sql = "SELECT * FROM " + tabla + " ORDER BY " + columnaId;
        try (Connection cn = conexion.abrir();
             Statement sentencia = cn.createStatement();
             ResultSet filas = sentencia.executeQuery(sql)) {
            while (filas.next()) {
                lista.add(leerFila(filas));
            }
        }
        idsLeidos = new HashSet<>();
        for (T registro : lista) idsLeidos.add(obtenerId.applyAsInt(registro));
        return lista;
    }

    @Override
    public void guardarTodos(List<T> registros) throws SQLException {
        Set<Integer> ids = new HashSet<>();
        for (T registro : registros) {
            int id = obtenerId.applyAsInt(registro);
            if (id <= 0 || !ids.add(id)) {
                throw new IllegalArgumentException("ID no valido o repetido: " + id);
            }
        }

        try (Connection cn = conexion.abrir()) {
            cn.setAutoCommit(false);
            try {
                // Eliminar solo registros conocidos que fueron borrados en el formulario.
                Set<Integer> eliminados = new HashSet<>(idsLeidos);
                try (PreparedStatement sentencia = cn.prepareStatement(sqlGuardar)) {
                    for (T registro : registros) {
                        asignar(sentencia, registro);
                        sentencia.addBatch();
                    }
                    sentencia.executeBatch();
                }
                eliminados.removeAll(ids);
                eliminar(cn, eliminados);
                cn.commit();
                idsLeidos = ids;
            } catch (SQLException | RuntimeException error) {
                try {
                    cn.rollback();
                } catch (SQLException rollback) {
                    error.addSuppressed(rollback);
                }
                throw error;
            }
        }
    }

    private void eliminar(Connection cn, Set<Integer> ids) throws SQLException {
        if (ids.isEmpty()) return;
        String sql = "DELETE FROM " + tabla + " WHERE " + columnaId + " = ?";
        try (PreparedStatement sentencia = cn.prepareStatement(sql)) {
            for (int id : ids) {
                sentencia.setInt(1, id);
                sentencia.addBatch();
            }
            sentencia.executeBatch();
        }
    }
}
