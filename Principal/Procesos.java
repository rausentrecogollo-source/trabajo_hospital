import clases.*;
import clases.empleado.*;
import javax.swing.JOptionPane;

public class Procesos {
    private ModeloDatos modelo;

    public Procesos() {
        modelo = new ModeloDatos();
        menu();
    }

    private void menu() {
        int op;
        do {
            op = Integer.parseInt(JOptionPane.showInputDialog(
                "=== HOSPITAL ===\n" +
                "1. Registrar Paciente\n" +
                "2. Registrar Empleado\n" +
                "3. Registrar Médico\n" +
                "4. Registrar Cita\n" +
                "5. Imprimir Todo\n" +
                "6. Salir\n" +
                "Opción:"
            ));

            switch (op) {
                case 1 -> registrarPaciente();
                case 2 -> registrarEmpleado();
                case 3 -> registrarMedico();
                case 4 -> registrarCita();
                case 5 -> imprimirTodo();
            }
        } while (op != 6);
    }

    private void registrarPaciente() {
        Paciente p = new Paciente();
        p.registrarDatos();
        modelo.registrarPaciente(p);
    }

    private void registrarEmpleado() {
        String tipo = JOptionPane.showInputDialog("Tipo (planilla/eventual):");
        if (tipo.equalsIgnoreCase("planilla")) {
            EmpleadoPlanilla e = new EmpleadoPlanilla();
            e.registrarDatos();
            modelo.registrarEmpleadoPlanilla(e);
        } else {
            EmpleadoEventual e = new EmpleadoEventual();
            e.registrarDatos();
            modelo.registrarEmpleadoEventual(e);
        }
    }

    private void registrarMedico() {
        Medico m = new Medico();
        m.registrarDatos();
        modelo.registrarMedico(m);
    }

    private void registrarCita() {
        String dni = JOptionPane.showInputDialog("DNI Paciente:");
        Paciente p = modelo.buscarPaciente(dni);
        if (p == null) { JOptionPane.showMessageDialog(null, "Paciente no encontrado"); return; }

        String nombreMed = JOptionPane.showInputDialog("Nombre Médico:");
        Medico m = modelo.buscarMedicoPorNombre(nombreMed);
        if (m == null) { JOptionPane.showMessageDialog(null, "Médico no encontrado"); return; }

        String serv = JOptionPane.showInputDialog("Servicio:");
        String fecha = JOptionPane.showInputDialog("Fecha (dd/mm/aaaa):");
        String hora = JOptionPane.showInputDialog("Hora (HH:mm):");

        CitaMedica c = new CitaMedica(p, m, serv, fecha, hora);
        modelo.registrarCita(c);
    }

    private void imprimirTodo() {
        System.out.println("\n=== PACIENTES ===");
        modelo.imprimirPacientes();
        System.out.println("\n=== EMPLEADOS PLANILLA ===");
        modelo.imprimirEmpleadosPlanilla();
        System.out.println("\n=== EMPLEADOS EVENTUAL ===");
        modelo.imprimirEmpleadosEventual();
        System.out.println("\n=== MÉDICOS ===");
        modelo.imprimirMedicos();
        System.out.println("\n=== CITAS ===");
        modelo.imprimirCitas();
    }
}