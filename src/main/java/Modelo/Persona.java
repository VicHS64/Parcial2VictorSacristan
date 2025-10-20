package Modelo;

public class Persona {
    public String nombre, direccion, telefono, fechaNac;

    public Persona(String nombre, String direccion, String telefono, String fechaNac) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNac = fechaNac;
    }

    public String mostrarInfo() {
        return "Nombre: " + nombre +
               "\nDirección: " + direccion +
               "\nTeléfono: " + telefono +
               "\nFecha Nac: " + fechaNac;
    }
}
