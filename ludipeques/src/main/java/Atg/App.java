package Atg;

// Importaciones
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

import Atg.aplicacion.ProductoServicio;
import Atg.aplicacion.ClienteServicio;
import Atg.dominio.Producto;
import Atg.dominio.Cliente;

import Atg.infraestructura.ProductoRepositorioFabrica;
import Atg.infraestructura.ClienteRepositorioFabrica;

import Atg.presentacion.ProductoConsola;
import Atg.presentacion.ClienteConsola;
import Atg.presentacion.ProductoVentana;
import Atg.presentacion.ClienteVentana;
import Atg.presentacion.VentanaGestion;

public class App {

    // Metodo principal
    public static void main(String[] args) throws Exception {

        // Validacion de argumentos
        if (args.length < 1 || args.length > 2) {
            throw new IllegalArgumentException(
                "Ingrese el archivo y el canal de salida, o GESTION TXT/JSON"
            );
        }

        // Ventana integrada de productos y clientes.
        if (args[0].equalsIgnoreCase("GESTION")) {
            String formato = args.length == 2
                ? args[1].toUpperCase(Locale.ROOT)
                : "JSON";
            iniciarGestion(formato);
            return;
        }

        // Identificacion del archivo
        String nombreArchivo = args[0];

        String archivo =
            Path.of(nombreArchivo).getFileName().toString();

        int posicion = archivo.lastIndexOf(".");

        if (posicion <= 0 || posicion == archivo.length() - 1) {
            throw new IllegalArgumentException(
                "El archivo debe tener una extension"
            );
        }

        String entidad =
            archivo.substring(0, posicion).toLowerCase(Locale.ROOT);

        String tipoArchivo =
            archivo.substring(posicion + 1).toUpperCase(Locale.ROOT);

        // Seleccion del canal de salida
        String canalSalida = args.length == 2
            ? args[1].toUpperCase(Locale.ROOT)
            : "CONSOLA";

        if (!canalSalida.equals("CONSOLA") &&
            !canalSalida.equals("VENTANA") &&
            !canalSalida.equals("FORMULARIO")) {

            throw new IllegalArgumentException(
                "Canal de salida no contemplado: " + canalSalida
            );
        }

        // Seleccion de la entidad
        switch (entidad) {

            case "datos" -> {

                ProductoServicio servicio = new ProductoServicio(
                    ProductoRepositorioFabrica.crear(
                        nombreArchivo, tipoArchivo
                    )
                );

                List<Producto> productos = servicio.getAll();

                if (canalSalida.equals("FORMULARIO")) {
                    new VentanaGestion().mostrarProductos(productos);
                    return;
                }

                mostrar(
                    productos,
                    canalSalida,
                    new ProductoConsola()::show,
                    new ProductoVentana(
                        "LudiPeques - Productos", 900, 500
                    )::show
                );
            }

            case "clientes" -> {

                ClienteServicio servicio = new ClienteServicio(
                    ClienteRepositorioFabrica.crear(
                        nombreArchivo, tipoArchivo
                    )
                );

                List<Cliente> clientes = servicio.getAll();

                if (canalSalida.equals("FORMULARIO")) {
                    new VentanaGestion().mostrarClientes(clientes);
                    return;
                }

                mostrar(
                    clientes,
                    canalSalida,
                    new ClienteConsola()::show,
                    new ClienteVentana(
                        "LudiPeques - Clientes", 1100, 500
                    )::show
                );
            }

            default -> throw new IllegalArgumentException(
                "Entidad no contemplada: " + entidad
            );
        }
    }

    private static void iniciarGestion(String formato) throws Exception {
        if (!formato.equals("TXT") && !formato.equals("JSON")) {
            throw new IllegalArgumentException("Formato de datos no permitido: " + formato);
        }

        String extension = formato.toLowerCase(Locale.ROOT);
        ProductoServicio productos = new ProductoServicio(
            ProductoRepositorioFabrica.crear("datos." + extension, formato));
        ClienteServicio clientes = new ClienteServicio(
            ClienteRepositorioFabrica.crear("clientes." + extension, formato));

        new VentanaGestion().mostrar(productos.getAll(), clientes.getAll());
    }

    // Metodo reutilizable de presentacion
    private static <T> void mostrar(
        List<T> lista,
        String canalSalida,
        Consumer<List<T>> consola,
        Consumer<List<T>> ventana)
    {
        if (canalSalida.equals("VENTANA")) {
            ventana.accept(lista);
        } else {
            consola.accept(lista);
        }
    }
}