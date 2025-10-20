package Test;

import Modelo.Profesor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProfesorTest {

    @Test
    public void testCalcularPago() {
        Profesor p = new Profesor("Ana", "Calle 1", "123", "01/01/1980", "987", "Ciencias", 10000, 10);
        double esperado = 10000 * 10 * 1.20;
        assertEquals(esperado, p.calcularPago(), 0.001);
    }
}
