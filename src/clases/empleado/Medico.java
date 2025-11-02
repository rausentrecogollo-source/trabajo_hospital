package clases.empleado;

import javax.swing.JOptionPane;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private int numeroConsultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        especialidad = JOptionPane.showInputDialog("Especialidad:");
        try {
            numeroConsultorio = Integer.parseInt(JOptionPane.showInputDialog("Número de consultorio:"));
        } catch (NumberFormatException e) {
            numeroConsultorio = 0;
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + numeroConsultorio);
        System.out.println("----------------------------------------");
    }

    public String getEspecialidad() { return especialidad; }
    public int getNumeroConsultorio() { return numeroConsultorio; }
}