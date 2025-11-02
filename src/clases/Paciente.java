package clases;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Paciente extends Persona {
    private int numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> listaMedicamentosAlergico;

    public Paciente() {
        this.listaMedicamentosAlergico = new ArrayList<>();
    }

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        try {
            numeroHistoriaClinica = Integer.parseInt(JOptionPane.showInputDialog("Número de historia clínica:"));
            sexo = JOptionPane.showInputDialog("Sexo:");
            grupoSanguineo = JOptionPane.showInputDialog("Grupo sanguíneo:");

            String alergico = JOptionPane.showInputDialog("¿Alergias a medicamentos? (sí/no):");
            if (alergico != null && alergico.equalsIgnoreCase("sí")) {
                String continuar;
                do {
                    String med = JOptionPane.showInputDialog("Nombre del medicamento:");
                    listaMedicamentosAlergico.add(med);
                    continuar = JOptionPane.showInputDialog("¿Otro? (sí/no):");
                } while (continuar != null && continuar.equalsIgnoreCase("sí"));
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Historia clínica debe ser numérica.");
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Historia Clínica: " + numeroHistoriaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo Sanguíneo: " + grupoSanguineo);
        if (!listaMedicamentosAlergico.isEmpty()) {
            System.out.println("Alergias:");
            for (String m : listaMedicamentosAlergico) {
                System.out.println("  - " + m);
            }
        }
        System.out.println("----------------------------------------");
    }

    // Getters
    public int getNumeroHistoriaClinica() { return numeroHistoriaClinica; }
    public String getSexo() { return sexo; }
    public String getGrupoSanguineo() { return grupoSanguineo; }
    public ArrayList<String> getListaMedicamentosAlergico() { return listaMedicamentosAlergico; }
}