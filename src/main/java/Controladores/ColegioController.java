package Controladores;

import Modelo.*;
import javax.swing.JOptionPane;

public class ColegioController {

    public Profesor[] registrarProfesores(int cantidad) {
        Profesor[] profesores = new Profesor[cantidad];

        for (int i = 0; i < cantidad; i++) {
            String nombre = JOptionPane.showInputDialog("Profesor " + (i+1) + " - Nombre:");
            String direccion = JOptionPane.showInputDialog("Dirección:");
            String telefono = JOptionPane.showInputDialog("Teléfono:");
            String fecha = JOptionPane.showInputDialog("Fecha Nacimiento:");
            String cedula = JOptionPane.showInputDialog("Cédula:");
            String area = JOptionPane.showInputDialog("Área:");
            double valorHora = Double.parseDouble(JOptionPane.showInputDialog("Valor por hora:"));
            int horasMes = Integer.parseInt(JOptionPane.showInputDialog("Horas trabajadas al mes:"));

            profesores[i] = new Profesor(nombre, direccion, telefono, fecha, cedula, area, valorHora, horasMes);
        }
        return profesores;
    }

    public Estudiante[] registrarEstudiantes(int cantidad) {
        Estudiante[] estudiantes = new Estudiante[cantidad];

        for (int i = 0; i < cantidad; i++) {
            String nombre = JOptionPane.showInputDialog("Estudiante " + (i+1) + " - Nombre:");
            String direccion = JOptionPane.showInputDialog("Dirección:");
            String telefono = JOptionPane.showInputDialog("Teléfono:");
            String fecha = JOptionPane.showInputDialog("Fecha Nacimiento:");
            String codigo = JOptionPane.showInputDialog("Código:");
            String grado = JOptionPane.showInputDialog("Grado:");
            double promedio = Double.parseDouble(JOptionPane.showInputDialog("Promedio:"));

            estudiantes[i] = new Estudiante(nombre, direccion, telefono, fecha, codigo, grado, promedio);
        }
        return estudiantes;
    }

    public String reporteEstudiantes(Estudiante[] lista) {
        String texto = "Lista de estudiantes\n";
        for (Estudiante e : lista) {
            texto += e.mostrarInfo() + "\n------------------\n";
        }
        return texto;
    }

    public String reporteProfesores(Profesor[] lista) {
        // Ordenar por salario (burbuja)
        for (int i = 0; i < lista.length - 1; i++) {
            for (int j = 0; j < lista.length - 1 - i; j++) {
                if (lista[j].calcularPago() > lista[j+1].calcularPago()) {
                    Profesor temp = lista[j];
                    lista[j] = lista[j+1];
                    lista[j+1] = temp;
                }
            }
        }

        String texto = "Lista de profesores\n";
        double totalPrestaciones = 0;

        for (Profesor p : lista) {
            texto += p.mostrarInfo() + "\n------------------\n";
            totalPrestaciones += p.calcularPrestaciones();
        }

        texto += "\nTOTAL PRESTACIONES SOCIALES: " + totalPrestaciones;
        return texto;
    }
}
