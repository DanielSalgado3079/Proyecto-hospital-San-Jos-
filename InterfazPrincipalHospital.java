import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Interfaz gráfica principal del Hospital San José.
 */
public class InterfazPrincipalHospital extends JFrame {

    private JPanel panel1;
    private JPanel panelBotones;
    private JButton button1; // Verificar Pago
    private JButton button2; // Mostrar Médicos
    private JButton button3; // Mostrar Pacientes
    private JButton button4; // Operar Cirujano
    private JButton button5; // Evaluar Síntomas
    private JButton button6; // Procesar Ingreso
    private JTextArea textArea1;
    private JLabel Titulo;

    //Datos del hospital
    private List<Medico> medicos;
    private List<MedicoCirujano> cirujanos;
    private List<Paciente> pacientes;
    private AtencionGestion atencion;

    /**
     * Constructor inicializa datos y registra eventos
     */
    public InterfazPrincipalHospital() {
        setTitle("Gestión Hospital San José");
        setContentPane(panel1);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        inicializarDatos();
        registrarEventos();
    }

    //Datos

    /**
     * Crea los 4 médicos, 4 cirujanos y 12 pacientes del enunciado.
     */
    private void inicializarDatos() {
        Paciente p1 = new Paciente("Juan Gómez", "1001", 35, "M", "H001", "Sanitas", 200.0, "Infarto");
        Paciente p2 = new Paciente("Lucía Lara", "1002", 28, "F", "H002", "Sura", 30.0, "Fiebre");
        Paciente p3 = new Paciente("Pedro Ruiz", "1003", 45, "M", "H003", "Nueva EPS", 150.0, "Dolor");
        Paciente p4 = new Paciente("María Torres", "1004", 52, "F", "H004", "Compensar", 80.0, "Infarto");
        Paciente p5 = new Paciente("Carlos Vega", "1005", 67, "M", "H005", "Sanitas", 300.0, "Fiebre");
        Paciente p6 = new Paciente("Ana Suárez", "1006", 19, "F", "H006", "Sura", 10.0, "Dolor");
        Paciente p7 = new Paciente("Luis Herrera", "1007", 41, "M", "H007", "Nueva EPS", 95.0, "Infarto");
        Paciente p8 = new Paciente("Sara Méndez", "1008", 33, "F", "H008", "Compensar", 175.0, "Fiebre");
        Paciente p9 = new Paciente("Tomás Ríos", "1009", 58, "M", "H009", "Sanitas", 60.0, "Dolor");
        Paciente p10 = new Paciente("Elena Pardo", "1010", 24, "F", "H010", "Sura", 120.0, "Infarto");
        Paciente p11 = new Paciente("Diego Núñez", "1011", 37, "M", "H011", "Nueva EPS", 45.0, "Fiebre");
        Paciente p12 = new Paciente("Carmen Flores", "1012", 61, "F", "H012", "Compensar", 85.0, "Dolor");

        pacientes = Arrays.asList(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);

        medicos = new ArrayList<>();
        medicos.add(new Medico("Carlos Pérez", "CC101", 45, "M", "Cardiología", "REG-001", Arrays.asList(p1, p2, p3)));
        medicos.add(new Medico("Ana Ríos", "CC102", 38, "F", "Pediatría", "REG-002", Arrays.asList(p4, p5, p6)));
        medicos.add(new Medico("Luis Mora", "CC103", 52, "M", "Medicina General", "REG-003", Arrays.asList(p7, p8, p9)));
        medicos.add(new Medico("Elena Sanz", "CC104", 41, "F", "Ginecología", "REG-004", Arrays.asList(p10, p11, p12)));

        cirujanos = new ArrayList<>();
        cirujanos.add(new MedicoCirujano("Marta Casas", "CC201", 47, "F", "Neurocirugía", "REG-005", Arrays.asList(p1, p3), "5", true));
        cirujanos.add(new MedicoCirujano("Jorge Valdés", "CC202", 55, "M", "Traumatología", "REG-006", Arrays.asList(p4, p7), "3", false));
        cirujanos.add(new MedicoCirujano("Sofía Ruiz", "CC203", 39, "F", "Cirugía Plástica", "REG-007", Arrays.asList(p2, p8), "7", true));
        cirujanos.add(new MedicoCirujano("Andrés Gil", "CC204", 50, "M", "Cirugía Cardiovascular", "REG-008", Arrays.asList(p5, p9), "2", false));

        atencion = new AtencionGestion();
    }

    //Eventos

    /**
     * Registra los ActionListeners sobre los botones
     */
    private void registrarEventos() {
        button1.addActionListener(e -> mostrarPacientes());   // Mostrar Pacientes
        button2.addActionListener(e -> mostrarMedicos());     // Mostrar Médicos
        button3.addActionListener(e -> evaluarSintomas());    // Evaluar Síntomas
        button4.addActionListener(e -> verificarPago());      // Verificar Pago
        button5.addActionListener(e -> operarCirujano());     // Operar Cirujano
        button6.addActionListener(e -> procesarIngreso());    // Procesar Ingreso
    }

    // Lógica de cada botón

    /**
     * Botón 3 Muestra todos los pacientes por consola
     * y abre la ventana InterfazPacientes.
     */
    private void mostrarPacientes() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("  PRESENTACIÓN PACIENTES");
        System.out.println("══════════════════════════════════════");
        for (Paciente p : pacientes) {
            System.out.println(p.presentarse());
        }
        new InterfazPacientes(pacientes).setVisible(true);
    }

    /**
     * Botón 2 Muestra todos los médicos y cirujanos por consola.
     */
    private void mostrarMedicos() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("  PRESENTACIÓN MÉDICOS");
        System.out.println("══════════════════════════════════════");
        for (Medico m : medicos) {
            System.out.println(m.presentarse());
        }
        System.out.println("\n  ── CIRUJANOS ──────────────────────");
        for (MedicoCirujano mc : cirujanos) {
            System.out.println(mc.presentarse());
        }
    }

    /**
     * Botón 5 El primer médico evalúa síntomas de sus pacientes.
     */
    private void evaluarSintomas() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("  EVALUAR SÍNTOMAS");
        System.out.println("══════════════════════════════════════");
        Medico dr = medicos.get(0);
        System.out.println("Dr. " + dr.getNombre() + " revisando pacientes:");
        for (Paciente p : dr.getListaPacientes()) {
            System.out.println("  Paciente: " + p.getNombre());
        }
        System.out.println();
        for (Paciente p : dr.getListaPacientes()) {
            String sint = p.getSintoma();
            int prioridad = switch (sint) {
                case "Infarto" -> 1;
                case "Fiebre" -> 2;
                case "Dolor" -> 3;
                default -> 4;
            };
            System.out.println("  El Dr. " + dr.getNombre()
                    + " evaluó el síntoma [" + sint
                    + "] y asignó Prioridad [" + prioridad + "]");
        }
    }

    /**
     * Botón 1 Cada paciente intenta pagar la consulta ($50).
     */
    private void verificarPago() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("  VERIFICAR PAGO");
        System.out.println("══════════════════════════════════════");
        for (Paciente p : pacientes) {
            System.out.println(p.verificarPresupuesto(50.0));
        }
    }

    /**
     * Botón 4 Cada cirujano verifica su quirófano y decide si opera ahí o no.
     */
    private void operarCirujano() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("  OPERAR CIRUJANO");
        System.out.println("══════════════════════════════════════");
        for (MedicoCirujano mc : cirujanos) {
            if (mc.isQuirofanoDisponible()) {
                System.out.println("El cirujano " + mc.getNombre()
                        + " está operando en el quirófano " + mc.getNumQuirofano());
            } else {
                System.out.println("Quirófano " + mc.getNumQuirofano()
                        + " ocupado — El cirujano " + mc.getNombre()
                        + " buscará otro quirófano.");
            }
        }
    }

    /**
     * Botón 6 La clase Atención asigna pabellón a cada paciente según EPS.
     */
    private void procesarIngreso() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("  PROCESAR INGRESO — CLASE ATENCIÓN");
        System.out.println("══════════════════════════════════════");
        for (Paciente p : pacientes) {
            System.out.println(atencion.procesarIngreso(p));
        }
    }

    /**
     * Botón 7 Limpia la consola imprimiendo líneas en blanco.
     */
    private void limpiarConsola() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
        System.out.println("  Consola limpiada.");
    }
}