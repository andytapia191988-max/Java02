package Atg;

import java.nio.file.Path;
import java.util.Locale;

import Atg.aplicacion.ClienteServicio;
import Atg.aplicacion.ProductoServicio;
import Atg.dominio.Configuracion;
import Atg.infraestructura.ClienteRepositorioFabrica;
import Atg.infraestructura.ProductoRepositorioFabrica;
import Atg.infraestructura.ConfiguracionRepositorio;
import Atg.presentacion.ClienteConsola;
import Atg.presentacion.ProductoConsola;
import Atg.presentacion.ClienteVentana;
import Atg.presentacion.ProductoVentana;
import Atg.presentacion.VentanaGestion;

public class App {

    public static void main(String[] args) throws Exception {
        Configuracion config = argumentos(args);
        String archivo = config.getNombreArchivo();
        if (archivo != null && archivo.isBlank()) archivo = null;
        String formato = normalizar(config.getTipoArchivo(), archivo == null ? "JSON" : extension(archivo));
        String canal = normalizar(config.getCanalSalida(), "FORMULARIO");

        if (!formato.equals("TXT") && !formato.equals("JSON")) {
            throw new IllegalArgumentException("Formato no contemplado: " + formato);
        }
        if (!canal.equals("FORMULARIO") && !canal.equals("VENTANA") && !canal.equals("CONSOLA")) {
            throw new IllegalArgumentException("Canal no contemplado: " + canal);
        }
        if (archivo == null || archivo.isBlank()) {
            String ext = formato.toLowerCase(Locale.ROOT);
            ProductoServicio productos = productoServicio("datos." + ext, formato);
            ClienteServicio clientes = clienteServicio("clientes." + ext, formato);

            if (canal.equals("FORMULARIO")) {
                new VentanaGestion().mostrar(productos.gestionar(), clientes.gestionar());
            } else {
                mostrarProductos(productos, canal);
                mostrarClientes(clientes, canal);
            }
        } else {
            if (!formato.equals(extension(archivo))) {
                throw new IllegalArgumentException("El tipoArchivo no coincide con la extension.");
            }
            String nombre = Path.of(archivo).getFileName().toString();
            String entidad = nombre.substring(0, nombre.lastIndexOf(".")).toLowerCase(Locale.ROOT);
            switch (entidad) {
                case "datos" -> mostrarProductos(productoServicio(archivo, formato), canal);
                case "clientes" -> mostrarClientes(clienteServicio(archivo, formato), canal);
                default -> throw new IllegalArgumentException("Entidad no contemplada: " + entidad);
            }
        }
    }

    // El archivo de configuracion es opcional.
    static Configuracion argumentos(String[] args) throws Exception {
        if (args.length > 2) {
            throw new IllegalArgumentException("Ingrese como maximo dos argumentos.");
        }
        if (args.length == 0) {
            return new Configuracion(null, "JSON", "FORMULARIO");
        }
        if (args[0].equalsIgnoreCase("--config")) {
            return new ConfiguracionRepositorio().leer(args.length == 2 ? args[1] : "config.json");
        }
        if (args[0].equalsIgnoreCase("GESTION")) {
            return new Configuracion(null, args.length == 2 ? args[1] : "JSON", "FORMULARIO");
        }
        if (args[0].equalsIgnoreCase("config.json") && args.length == 1) {
            return new ConfiguracionRepositorio().leer(args[0]);
        }
        return new Configuracion(args[0], extension(args[0]),
            args.length == 2 ? args[1] : "CONSOLA");
    }

    private static String normalizar(String valor, String defecto) {
        return valor == null || valor.isBlank()
            ? defecto : valor.trim().toUpperCase(Locale.ROOT);
    }

    private static String extension(String ruta) {
        String nombre = Path.of(ruta).getFileName().toString();
        int posicion = nombre.lastIndexOf(".");
        if (posicion <= 0 || posicion == nombre.length() - 1) {
            throw new IllegalArgumentException("El archivo debe tener una extension.");
        }
        return nombre.substring(posicion + 1).toUpperCase(Locale.ROOT);
    }

    private static ProductoServicio productoServicio(String archivo, String formato) {
        return new ProductoServicio(ProductoRepositorioFabrica.crear(archivo, formato));
    }

    private static ClienteServicio clienteServicio(String archivo, String formato) {
        return new ClienteServicio(ClienteRepositorioFabrica.crear(archivo, formato));
    }

    private static void mostrarProductos(ProductoServicio servicio, String canal) throws Exception {
        switch (canal) {
            case "FORMULARIO" -> new VentanaGestion().mostrarProductos(servicio.gestionar());
            case "VENTANA" -> new ProductoVentana("LudiPeques - Productos", 900, 500).show(servicio.getAll());
            case "CONSOLA" -> new ProductoConsola().show(servicio.getAll());
        }
    }

    private static void mostrarClientes(ClienteServicio servicio, String canal) throws Exception {
        switch (canal) {
            case "FORMULARIO" -> new VentanaGestion().mostrarClientes(servicio.gestionar());
            case "VENTANA" -> new ClienteVentana("LudiPeques - Clientes", 1100, 500).show(servicio.getAll());
            case "CONSOLA" -> new ClienteConsola().show(servicio.getAll());
        }
    }
}
