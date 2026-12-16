package Atg.presentacion;

// Importaciones
import java.util.List;
import java.util.function.Function;

import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class VentanaTabla {

    // Atributos
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public VentanaTabla(String titulo, int ancho, int alto) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Metodos
    public <T> void show(
        String[] columnas,
        List<T> lista,
        Function<T, Object[]> convertir)
    {
        SwingUtilities.invokeLater(
            () -> dibujar(columnas, lista, convertir)
        );
    }

    private <T> void dibujar(
        String[] columnas,
        List<T> lista,
        Function<T, Object[]> convertir)
    {
        // Creacion de la ventana
        JFrame ventana = new JFrame(titulo);

        // Configuracion de su geometria
        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Configuracion del modelo de datos
        DefaultTableModel modelo =
            new DefaultTableModel(columnas, 0) {

                @Override
                public boolean isCellEditable(int fila, int columna) {
                    return false;
                }
            };

        // Agregacion de los registros
        for (T elemento : lista) {
            modelo.addRow(convertir.apply(elemento));
        }

        // Creacion de la tabla
        JTable tabla = new JTable(modelo);

        // Agregacion de la tabla a la ventana
        JScrollPane panel = new JScrollPane(tabla);

        ventana.add(panel);
        ventana.setVisible(true);
    }
}