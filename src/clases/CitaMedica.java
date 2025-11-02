package clases;

import clases.empleado.Medico;

public class CitaMedica {
    private Paciente paciente;
    private Medico medico;
    private String servicio;
    private String fechaCita;
    private String horaCita;

    public CitaMedica(Paciente paciente, Medico medico, String servicio, String fechaCita, String horaCita) {
        this.paciente = paciente;
        this.medico = medico;
        this.servicio = servicio;
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
    }

    public void imprimirInformacion() {
        System.out.println("=== CITA MÉDICA ===");
        System.out.println("Paciente: " + paciente.getNombre() + " " + paciente.getApellido());
        System.out.println("Médico: " + medico.getNombre() + " " + medico.getApellido());
        System.out.println("Especialidad: " + medico.getEspecialidad());
        System.out.println("Consultorio: " + medico.getNumeroConsultorio());
        System.out.println("Servicio: " + servicio);
        System.out.println("Fecha: " + fechaCita + " | Hora: " + horaCita);
        System.out.println("----------------------------------------");
    }

    // Getters
    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }
}