package Modelo;

public class Estudiante extends Persona {
    public String codigo, grado;
    public double promedio;

    public Estudiante(String nombre, String direccion, String telefono, String fechaNac,
                      String codigo, String grado, double promedio) {
        super(nombre, direccion, telefono, fechaNac);
        this.codigo = codigo;
        this.grado = grado;
        this.promedio = promedio;
    }

    // Polimorfismo por sobrecarga
    public String mostrarInfo(String mensaje) {
        return mensaje + "\n" + mostrarInfo();
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() +
               "\nCódigo: " + codigo +
               "\nGrado: " + grado +
               "\nPromedio: " + promedio;
    }
}
