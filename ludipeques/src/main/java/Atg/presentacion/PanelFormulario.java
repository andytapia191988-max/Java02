package Atg.presentacion;

import Atg.aplicacion.RegistroGestion;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.function.Function;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Presentacion reutilizable: campos, acciones y tabla.
 * La logica de consulta y cambios pertenece a RegistroGestion.
 */
public class PanelFormulario<T> extends JPanel {

    private final RegistroGestion<T> registro;
    private final Function<String[], T> construir;
    private final Function<T, Object[]> convertir;
    private final JTextField[] campos;
    private final DefaultTableModel modelo;
    private final JTable tabla;
    private final JLabel estado = new JLabel();

    public PanelFormulario(
            String titulo, String[] columnas, RegistroGestion<T> registro,
            Function<String[], T> construir, Function<T, Object[]> convertir) {

        this.registro = registro;
        this.construir = construir;
        this.convertir = convertir;
        this.campos = new JTextField[columnas.length];

        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFillsViewportHeight(true);
        tabla.setRowHeight(22);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(48);
        tabla.getColumnModel().getColumn(0).setMaxWidth(65);

        for (int i = 1; i < columnas.length; i++) {
            int ancho = switch (columnas[i]) {
                case "Descripcion", "Direccion" -> 180;
                case "Email" -> 175;
                case "Nombre" -> 135;
                case "Cedula", "Telefono" -> 105;
                default -> 85;
            };
            tabla.getColumnModel().getColumn(i).setPreferredWidth(ancho);
        }

        JPanel izquierda = new JPanel(new BorderLayout(0, 8));
        izquierda.setBorder(BorderFactory.createTitledBorder("Formulario de " + titulo));
        izquierda.setPreferredSize(new Dimension(390, 400));
        JPanel editor = new JPanel(new BorderLayout());
        editor.add(crearCampos(columnas), BorderLayout.CENTER);
        editor.add(crearBotones(), BorderLayout.SOUTH);
        izquierda.add(editor, BorderLayout.NORTH);

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.setBorder(BorderFactory.createTitledBorder("Registros"));
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setColumnHeaderView(tabla.getTableHeader());
        derecha.add(scroll, BorderLayout.CENTER);

        add(izquierda, BorderLayout.WEST);
        add(derecha, BorderLayout.CENTER);
        add(estado, BorderLayout.SOUTH);

        tabla.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                int fila = tabla.convertRowIndexToModel(tabla.getSelectedRow());
                llenarCampos(registro.getAll().get(fila));
            }
        });

        actualizarTabla();
        nuevo();
    }

    private JPanel crearCampos(String[] columnas) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        for (int i = 0; i < columnas.length; i++) {
            GridBagConstraints c = new GridBagConstraints();
            c.gridy = i;
            c.gridx = 0;
            c.anchor = GridBagConstraints.WEST;
            c.insets = new Insets(5, 4, 5, 8);
            panel.add(new JLabel(columnas[i] + ":"), c);

            campos[i] = new JTextField(18);
            c.gridx = 1;
            c.weightx = 1;
            c.fill = GridBagConstraints.HORIZONTAL;
            panel.add(campos[i], c);
        }

        return panel;
    }

    private JPanel crearBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 8));
        agregarBoton(panel, "Nuevo", this::nuevo);
        agregarBoton(panel, "Consultar", this::consultar);
        agregarBoton(panel, "Grabar", this::grabar);
        agregarBoton(panel, "Borrar", this::borrar);
        return panel;
    }

    private void agregarBoton(JPanel panel, String texto, Runnable accion) {
        JButton boton = new JButton(texto);
        boton.addActionListener(evento -> {
            try {
                accion.run();
            } catch (IllegalArgumentException | IllegalStateException | ArithmeticException error) {
                JOptionPane.showMessageDialog(this, error.getMessage(),
                    "Revisar datos", JOptionPane.WARNING_MESSAGE);
            }
        });
        panel.add(boton);
    }

    private void actualizarTabla() {
        tabla.clearSelection();
        modelo.setRowCount(0);

        for (T elemento : registro.getAll()) {
            modelo.addRow(convertir.apply(elemento));
        }
    }

    private void llenarCampos(T elemento) {
        Object[] valores = convertir.apply(elemento);
        for (int i = 0; i < campos.length; i++) {
            campos[i].setText(String.valueOf(valores[i]));
        }
    }

    private int leerId() {
        return ValidacionFormulario.enteroPositivo(campos[0].getText(), "ID");
    }

    private void nuevo() {
        tabla.clearSelection();
        for (JTextField campo : campos) {
            campo.setText("");
        }
        campos[0].setText(String.valueOf(registro.siguienteId()));
        campos[1].requestFocusInWindow();
        informar("Nuevo registro");
    }

    private void consultar() {
        int id = leerId();
        T encontrado = registro.consultar(id)
            .orElseThrow(() -> new IllegalArgumentException("No existe el ID " + id + "."));

        llenarCampos(encontrado);
        seleccionarId(id);
        informar("Registro encontrado");
    }

    private void grabar() {
        String[] valores = new String[campos.length];
        for (int i = 0; i < campos.length; i++) {
            valores[i] = campos[i].getText().trim();
        }

        int id = leerId();
        T elemento = construir.apply(valores);
        boolean existe = registro.consultar(id).isPresent();

        if (existe && JOptionPane.showConfirmDialog(this,
                "Actualizar el registro " + id + "?", "Confirmar",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }

        registro.grabar(elemento);
        actualizarTabla();
        seleccionarId(id);
        llenarCampos(elemento);
        informar(existe ? "Registro actualizado y guardado" : "Registro agregado y guardado");
    }

    private void borrar() {
        int id = leerId();
        if (registro.consultar(id).isEmpty()) {
            throw new IllegalArgumentException("No existe el ID " + id + ".");
        }

        if (JOptionPane.showConfirmDialog(this, "Borrar el registro " + id + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }

        registro.borrar(id);
        actualizarTabla();
        nuevo();
        informar("Registro eliminado del archivo");
    }

    private void seleccionarId(int id) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (Integer.toString(id).equals(String.valueOf(modelo.getValueAt(i, 0)))) {
                int filaVisible = tabla.convertRowIndexToView(i);
                tabla.setRowSelectionInterval(filaVisible, filaVisible);
                tabla.scrollRectToVisible(tabla.getCellRect(filaVisible, 0, true));
                return;
            }
        }
    }

    private void informar(String mensaje) {
        estado.setText(mensaje + " | Total: " + registro.getAll().size()
            + " | Archivo de datos");
    }
}
