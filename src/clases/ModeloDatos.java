package clases;

import clases.empleado.*;
import java.util.*;

public class ModeloDatos {
    private HashMap<String, Paciente> pacientes;
    private HashMap<String, EmpleadoPlanilla> empleadosPlanilla;
    private HashMap<String, EmpleadoEventual> empleadosEventual;
    private HashMap<String, Medico> medicos;
    private ArrayList<CitaMedica> citas;

    public ModeloDatos() {
        pacientes = new HashMap<>();
        empleadosPlanilla = new HashMap<>();
        empleadosEventual = new HashMap<>();
        medicos = new HashMap<>();
        citas = new ArrayList<>();
    }

    public void registrarPaciente(Paciente p) {
        if (!pacientes.containsKey(p.getNumeroDNI())) {
            pacientes.put(p.getNumeroDNI(), p);
            System.out.println("Paciente registrado: " + p.getNombre());
        } else {
            System.out.println("DNI duplicado.");
        }
    }

    public void registrarEmpleadoPlanilla(EmpleadoPlanilla e) {
        if (!empleadosPlanilla.containsKey(e.getNumeroDNI())) {
            empleadosPlanilla.put(e.getNumeroDNI(), e);
        }
    }

    public void registrarEmpleadoEventual(EmpleadoEventual e) {
        if (!empleadosEventual.containsKey(e.getNumeroDNI())) {
            empleadosEventual.put(e.getNumeroDNI(), e);
        }
    }

    public void registrarMedico(Medico m) {
        if (!medicos.containsKey(m.getNumeroDNI())) {
            medicos.put(m.getNumeroDNI(), m);
        }
    }

    public void registrarCita(CitaMedica c) {
        citas.add(c);
        c.imprimirInformacion();
    }

    public Paciente buscarPaciente(String dni) { return pacientes.get(dni); }
    public Medico buscarMedicoPorNombre(String nombre) {
        for (Medico m : medicos.values()) {
            if (m.getNombre().equalsIgnoreCase(nombre)) return m;
        }
        return null;
    }

    public void imprimirPacientes() {
        if (pacientes.isEmpty()) System.out.println("No hay pacientes.");
        else for (Paciente p : pacientes.values()) p.imprimirDatosPersona("");
    }

    public void imprimirEmpleadosPlanilla() {
        if (empleadosPlanilla.isEmpty()) System.out.println("No hay empleados por planilla.");
        else for (EmpleadoPlanilla e : empleadosPlanilla.values()) e.imprimirDatosPersona("");
    }

    public void imprimirEmpleadosEventual() {
        if (empleadosEventual.isEmpty()) System.out.println("No hay empleados eventuales.");
        else for (EmpleadoEventual e : empleadosEventual.values()) e.imprimirDatosPersona("");
    }

    public void imprimirMedicos() {
        if (medicos.isEmpty()) System.out.println("No hay médicos.");
        else for (Medico m : medicos.values()) m.imprimirDatosPersona("");
    }

    public void imprimirCitas() {
        if (citas.isEmpty()) System.out.println("No hay citas.");
        else for (CitaMedica c : citas) c.imprimirInformacion();
    }
}