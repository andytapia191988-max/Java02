package Atg.presentacion;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidacionFormularioTest {

    @Test
    void validaCantidadesYPrecios() {
        assertEquals(0, ValidacionFormulario.enteroNoNegativo("0", "Cantidad"));
        assertEquals(new BigDecimal("199.50"), ValidacionFormulario.precio("199,50"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.precio("-1"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.precio("12.345"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.precio("1E+100"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.enteroPositivo("0", "ID"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.enteroNoNegativo("-2", "Cantidad"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.enteroNoNegativo("1.5", "Cantidad"));
    }

    @Test
    void validaTextoYCorreo() {
        assertEquals("0000000001", ValidacionFormulario.digitos("0000000001", "Cedula"));
        assertEquals("cliente@example.com", ValidacionFormulario.email("cliente@example.com"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.obligatorio("  ", "Nombre"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.email("incorrecto"));
        assertThrows(IllegalArgumentException.class, () -> ValidacionFormulario.digitos("12A", "Telefono"));
    }
}
