package Atg.presentacion;

import Atg.aplicacion.RegistroGestion;
import Atg.dominio.Cliente;

import javax.swing.JPanel;

public class ClienteFormulario {

    public JPanel crear(RegistroGestion<Cliente> registro) {
        String[] columnas = {"ID", "Cedula", "Nombre", "Telefono", "Email", "Direccion"};

        return new PanelFormulario<>("cliente", columnas, registro,
            this::construir, this::convertir);
    }

    private Cliente construir(String[] valores) {
        return new Cliente(
            ValidacionFormulario.enteroPositivo(valores[0], "ID"),
            ValidacionFormulario.digitos(valores[1], "Cedula"),
            ValidacionFormulario.obligatorio(valores[2], "el nombre"),
            ValidacionFormulario.digitos(valores[3], "Telefono"),
            ValidacionFormulario.email(valores[4]),
            ValidacionFormulario.obligatorio(valores[5], "la direccion")
        );
    }

    private Object[] convertir(Cliente cliente) {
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
