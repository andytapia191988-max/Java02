package Atg.infraestructura;

import Atg.dominio.Cliente;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteRepositorioDB extends RepositorioDB<Cliente> implements ClienteRepositorio {

    private static final String GUARDAR = """
        INSERT INTO cliente (idCliente, cedula, nombre, telefono, email, direccion)
        VALUES (?, ?, ?, ?, ?, ?) AS nuevo
        ON DUPLICATE KEY UPDATE cedula = nuevo.cedula, nombre = nuevo.nombre,
        telefono = nuevo.telefono, email = nuevo.email, direccion = nuevo.direccion
        """;

    public ClienteRepositorioDB(ConexionDB conexion) {
        super(conexion, "cliente", "idCliente", GUARDAR, Cliente::getIdCliente);
    }

    @Override
    protected Cliente leerFila(ResultSet fila) throws SQLException {
        return new Cliente(
            fila.getInt("idCliente"),
            fila.getString("cedula"),
            fila.getString("nombre"),
            fila.getString("telefono"),
            fila.getString("email"),
            fila.getString("direccion")
        );
    }

    @Override
    protected void asignar(PreparedStatement sentencia, Cliente cliente) throws SQLException {
        sentencia.setInt(1, cliente.getIdCliente());
        sentencia.setString(2, cliente.getCedula());
        sentencia.setString(3, cliente.getNombre());
        sentencia.setString(4, cliente.getTelefono());
        sentencia.setString(5, cliente.getEmail());
        sentencia.setString(6, cliente.getDireccion());
    }
}
