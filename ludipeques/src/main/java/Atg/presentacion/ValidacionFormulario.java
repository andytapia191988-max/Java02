package Atg.presentacion;

import java.math.BigDecimal;

/** Convierte y valida el texto introducido en los campos Swing. */
public final class ValidacionFormulario {

    private ValidacionFormulario() {}

    public static String obligatorio(String texto, String campo) {
        String valor = texto.trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("Ingrese " + campo + ".");
        }
        return valor;
    }

    public static int enteroPositivo(String texto, String campo) {
        int valor = enteroNoNegativo(texto, campo);
        if (valor == 0) {
            throw new IllegalArgumentException(campo + " debe ser mayor que cero.");
        }
        return valor;
    }

    public static int enteroNoNegativo(String texto, String campo) {
        try {
            int valor = Integer.parseInt(texto.trim());
            if (valor < 0) {
                throw new NumberFormatException();
            }
            return valor;
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException(campo + " debe ser un entero no negativo.");
        }
    }

    public static BigDecimal precio(String texto) {
        try {
            BigDecimal valor = new BigDecimal(texto.trim().replace(',', '.'));
            if (valor.signum() < 0 || valor.scale() > 2 || valor.precision() > 12
                    || valor.scale() < 0) {
                throw new NumberFormatException();
            }
            return valor.setScale(2);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Ingrese un precio valido, no negativo y con hasta dos decimales.");
        }
    }

    public static String digitos(String texto, String campo) {
        String valor = obligatorio(texto, campo);
        if (!valor.matches("[0-9]+")) {
            throw new IllegalArgumentException(campo + " debe contener solo numeros.");
        }
        return valor;
    }

    public static String email(String texto) {
        String valor = obligatorio(texto, "el correo electronico");
        if (!valor.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Ingrese un correo electronico valido.");
        }
        return valor;
    }
}
