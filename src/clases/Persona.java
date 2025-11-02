package clases;

import javax.swing.JOptionPane;

public class Persona {
    private String numeroDNI;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String direccion;
    private String ciudadProcedencia;

    public void imprimirDatosPersona(String datos) {
        datos += "DNI: " + numeroDNI + "\n";
        datos += "Nombre: " + nombre + "\n";
        datos += "Apellido: " + apellido + "\n";
        datos += "Fecha Nacimiento: " + fechaNacimiento + "\n";
        datos += "Dirección: " + direccion + "\n";
        datos += "Ciudad: " + ciudadProcedencia + "\n";
        System.out.println(datos);
    }

    public void registrarDatos() {
        try {
            numeroDNI = JOptionPane.showInputDialog("Ingrese DNI:");
            nombre = JOptionPane.showInputDialog("Ingrese nombre:");
            apellido = JOptionPane.showInputDialog("Ingrese apellido:");
            fechaNacimiento = JOptionPane.showInputDialog("Fecha nacimiento (dd/mm/aaaa):");
            direccion = JOptionPane.showInputDialog("Dirección:");
            ciudadProcedencia = JOptionPane.showInputDialog("Ciudad de procedencia:");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al registrar datos.");
        }
    }

    // Getters y Setters
    public String getNumeroDNI() { return numeroDNI; }
    public void setNumeroDNI(String numeroDNI) { this.numeroDNI = numeroDNI; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudadProcedencia() { return ciudadProcedencia; }
    public void setCiudadProcedencia(String ciudadProcedencia) { this.ciudadProcedencia = ciudadProcedencia; }
}