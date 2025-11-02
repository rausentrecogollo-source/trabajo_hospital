package clases.empleado;

import javax.swing.JOptionPane;

public class EmpleadoPlanilla extends Empleado {
    private double salarioMensual;
    private double porcentajeAdicionalPorHoraExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        try {
            salarioMensual = Double.parseDouble(JOptionPane.showInputDialog("Salario mensual:"));
            porcentajeAdicionalPorHoraExtra = Double.parseDouble(JOptionPane.showInputDialog("Porcentaje adicional por hora extra:"));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valores numéricos inválidos.");
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Salario Mensual: " + salarioMensual);
        System.out.println("Porcentaje Hora Extra: " + porcentajeAdicionalPorHoraExtra + "%");
        System.out.println("----------------------------------------");
    }

    public double getSalarioMensual() { return salarioMensual; }
    public double getPorcentajeAdicionalPorHoraExtra() { return porcentajeAdicionalPorHoraExtra; }
}