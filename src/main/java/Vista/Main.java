package Vista;

import Controladores.ColegioController;
import Modelo.*;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        ColegioController control = new ColegioController();

        int numProf = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos profesores desea registrar?"));
        Profesor[] profesores = control.registrarProfesores(numProf);

        int numEst = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos estudiantes desea registrar?"));
        Estudiante[] estudiantes = control.registrarEstudiantes(numEst);

        // Mostrar reportes
        JOptionPane.showMessageDialog(null, control.reporteEstudiantes(estudiantes));
        JOptionPane.showMessageDialog(null, control.reporteProfesores(profesores));
    }
}
