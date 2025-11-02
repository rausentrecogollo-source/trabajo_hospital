package clases.empleado;

import javax.swing.JOptionPane;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        try {
            honorariosPorHora = Double.parseDouble(JOptionPane.showInputDialog("Honorarios por hora:"));
        } catch (NumberFormatException e) {
            honorariosPorHora = 0;
        }
        fechaTerminoContrato = JOptionPane.showInputDialog("Fecha término contrato (dd/mm/aaaa):");
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Honorarios por Hora: " + honorariosPorHora);
        System.out.println("Fecha Término: " + fechaTerminoContrato);
        System.out.println("----------------------------------------");
    }

    public double getHonorariosPorHora() { return honorariosPorHora; }
    public String getFechaTerminoContrato() { return fechaTerminoContrato; }
}