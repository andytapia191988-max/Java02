package Atg.infraestructura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToIntFunction;

/** Consulta e insercion JDBC compartidas por las dos entidades. */
abstract class RepositorioDB<T> implements Repositorio<T> {

    private final ConexionDB conexion;
    private final String tabla;
    private final String columnaId;
    private final String sqlInsert;
    private final ToIntFunction<T> obtenerId;

    protected RepositorioDB(ConexionDB conexion, String tabla, String columnaId,
                            String sqlInsert, ToIntFunction<T> obtenerId) {
        this.conexion = conexion;
        this.tabla = tabla;
        this.columnaId = columnaId;
        this.sqlInsert = sqlInsert;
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
            while (filas.next()) lista.add(leerFila(filas));
        }
        return lista;
    }

    private boolean existe(Connection cn, int id) throws SQLException {
        String sql = "SELECT 1 FROM " + tabla + " WHERE " + columnaId + " = ?";
        try (PreparedStatement sentencia = cn.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet filas = sentencia.executeQuery()) {
                return filas.next();
            }
        }
    }

    @Override
    public void insertar(T registro) throws SQLException {
        int id = obtenerId.applyAsInt(registro);
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        try (Connection cn = conexion.abrir()) {
            if (existe(cn, id)) throw new IllegalArgumentException("El ID ya existe: " + id);
            try (PreparedStatement sentencia = cn.prepareStatement(sqlInsert)) {
                asignar(sentencia, registro);
                if (sentencia.executeUpdate() != 1) {
                    throw new SQLException("No se pudo insertar el registro.");
                }
            }
        }
    }

    @Override
    public String origen() { return "Base de datos MySQL"; }
}