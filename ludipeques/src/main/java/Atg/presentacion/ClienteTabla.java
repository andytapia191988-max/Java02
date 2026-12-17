package Atg.presentacion;

import Atg.dominio.Cliente;

/** Columnas y conversion de Cliente compartidas por Swing y HTML. */
public final class ClienteTabla {

    private ClienteTabla() {}

    public static String[] columnas() {
        return new String[] {"ID", "Cedula", "Nombre", "Telefono", "Email", "Direccion"};
    }

    public static Object[] fila(Cliente cliente) {
        return new Object[] {
            cliente.getIdCliente(),
            cliente.getCedula(),
            cliente.getNombre(),
            cliente.getTelefono(),
            cliente.getEmail(),
            cliente.getDireccion()
        };
    }
}
