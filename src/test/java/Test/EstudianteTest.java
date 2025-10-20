package Test;

import Modelo.Estudiante;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstudianteTest {

    @Test
    public void testMostrarInfo() {
        Estudiante est = new Estudiante(
            "Laura Gómez", "Carrera 10", "311555888", "10/02/2005",
            "E001", "11B", 4.5
        );

        String info = est.mostrarInfo();

        assertTrue(info.contains("Laura Gómez"), "Debe contener el nombre del estudiante");
        assertTrue(info.contains("E001"), "Debe contener el código del estudiante");
        assertTrue(info.contains("4.5"), "Debe contener el promedio del estudiante");
    }

    @Test
    public void testMostrarInfoConMensaje() {
        Estudiante est = new Estudiante(
            "Laura Gómez", "Carrera 10", "311555888", "10/02/2005",
            "E001", "11B", 4.5
        );

        String mensaje = "Datos del estudiante:";
        String resultado = est.mostrarInfo(mensaje);

        assertTrue(resultado.contains(mensaje), "Debe incluir el mensaje inicial");
        assertTrue(resultado.contains("Laura Gómez"), "Debe contener el nombre del estudiante");
        assertTrue(resultado.contains("E001"), "Debe contener el código del estudiante");
    }
}
