package Modelo;

public class Profesor extends Persona {
    public String cedula, area;
    public double valorHora;
    public int horasMes;

    public Profesor(String nombre, String direccion, String telefono, String fechaNac,
                    String cedula, String area, double valorHora, int horasMes) {
        super(nombre, direccion, telefono, fechaNac);
        this.cedula = cedula;
        this.area = area;
        this.valorHora = valorHora;
        this.horasMes = horasMes;
    }

    public double calcularPago() {
        double pago = valorHora * horasMes;
        double extra = pago * 0.20;
        return pago + extra;
    }

    public double calcularPrestaciones() {
        return calcularPago() * 0.17;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() +
               "\nCédula: " + cedula +
               "\nÁrea: " + area +
               "\nPago Total: " + calcularPago() +
               "\nPrestaciones: " + calcularPrestaciones();
    }
}
