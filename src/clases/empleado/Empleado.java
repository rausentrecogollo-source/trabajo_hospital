package clases.empleado;

import clases.Persona;
import javax.swing.JOptionPane;

public class Empleado extends Persona {
    private String codigoEmpleado;
    private int numeroHorasExtras;
    private String fechaIngreso;
    private String area;
    private String cargo;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        codigoEmpleado = JOptionPane.showInputDialog("Código de empleado:");
        try {
            numeroHorasExtras = Integer.parseInt(JOptionPane.showInputDialog("Horas extras:"));
        } catch (NumberFormatException e) {
            numeroHorasExtras = 0;
        }
        fechaIngreso = JOptionPane.showInputDialog("Fecha ingreso (dd/mm/aaaa):");
        area = JOptionPane.showInputDialog("Área:");
        cargo = JOptionPane.showInputDialog("Cargo:");
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Código: " + codigoEmpleado);
        System.out.println("Horas Extras: " + numeroHorasExtras);
        System.out.println("Fecha Ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
    }

    // Getters
    public String getCodigoEmpleado() { return codigoEmpleado; }
    public int getNumeroHorasExtras() { return numeroHorasExtras; }
    public String getFechaIngreso() { return fechaIngreso; }
    public String getArea() { return area; }
    public String getCargo() { return cargo; }
}