import java.util.List;

/**
 * Representa a un médico que trabaja en el hospital.
 * Hereda de {@link Persona}.
 */
public class Medico extends Persona {

    /**
     * Especialidad médica
     */
    private String especialidad;

    /**
     * Número de registro profesional
     */
    private String numeroDeRegistro;

    /**
     * Lista de pacientes asignados
     */
    private List<Paciente> listaPacientes;

    // ─── Constructores ───────────────────────────────────────────────────────

    /**
     * Constructor por defecto
     */
    public Medico() {
    }

    /**
     * Constructor con atributos propios del médico.
     *
     * @param especialidad     especialidad médica
     * @param numeroDeRegistro número de registro
     * @param listaPacientes   lista de pacientes
     */
    public Medico(String especialidad, String numeroDeRegistro, List<Paciente> listaPacientes) {
        this.especialidad = especialidad;
        this.numeroDeRegistro = numeroDeRegistro;
        this.listaPacientes = listaPacientes;
    }

    /**
     * Constructor completo con atributos heredados de Persona.
     *
     * @param nombre           nombre del médico
     * @param DNI              documento de identidad
     * @param edad             edad en años
     * @param genero           género
     * @param especialidad     especialidad médica
     * @param numeroDeRegistro número de registro
     * @param listaPacientes   lista de pacientes
     */
    public Medico(String nombre, String DNI, int edad, String genero,
                  String especialidad, String numeroDeRegistro, List<Paciente> listaPacientes) {
        super(nombre, DNI, edad, genero);
        this.especialidad = especialidad;
        this.numeroDeRegistro = numeroDeRegistro;
        this.listaPacientes = listaPacientes;
    }

    // ─── Métodos ─────────────────────────────────────────────────────────────

    /**
     * Lista los pacientes asignados al médico usando un ciclo for-each.
     * ✅ CORRECCIÓN: se eliminó la llamada innecesaria a mostrarSintomas()
     * dentro de este método (causaba múltiples lecturas de Scanner).
     */
    public void revisarPacientes() {
        System.out.println("Dr. " + nombre + " revisando lista de pacientes:");
        for (Paciente paciente : listaPacientes) {
            System.out.println("  Paciente: " + paciente.getNombre());
        }
    }

    /**
     * Evalúa el síntoma de cada paciente y asigna prioridad usando {@code switch}.
     * <p>
     * ✅ CORRECCIÓN 1: se usaba {@code ==} para comparar Strings, lo cual
     * compara referencias en Java, no el contenido. Debe usarse {@code .equals()}.
     * <p>
     * ✅ CORRECCIÓN 2: el enunciado pide explícitamente usar {@code switch},
     * no if-else.
     * <p>
     * ✅ CORRECCIÓN 3: se llamaba mostrarSintomas() múltiples veces por paciente
     * (una por cada if), lo que con Scanner hubiera pedido input 3 veces.
     */
    public void asignarPrioridad() {
        for (Paciente paciente : listaPacientes) {
            String sintoma = paciente.mostrarSintomas();
            int prioridad;

            switch (sintoma) {
                case "Infarto":
                    prioridad = 1;
                    break;
                case "Fiebre":
                    prioridad = 2;
                    break;
                case "Dolor":
                    prioridad = 3;
                    break;
                default:
                    prioridad = 4;
                    break;
            }

            System.out.println("El Dr. " + nombre + " evaluó el síntoma ["
                    + sintoma + "] y asignó Prioridad [" + prioridad + "]");
        }
    }

    /**
     * ✅ Implementación del método abstracto de Persona.
     */
    @Override
    public String presentarse() {
        return "[Médico] Dr. " + nombre + " - Especialidad: " + especialidad;
    }

    // ─── Getters y Setters ───────────────────────────────────────────────────

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getNumeroDeRegistro() {
        return numeroDeRegistro;
    }

    public void setNumeroDeRegistro(String reg) {
        this.numeroDeRegistro = reg;
    }

    public List<Paciente> getListaPacientes() {
        return listaPacientes;
    }

    public void setListaPacientes(List<Paciente> lista) {
        this.listaPacientes = lista;
    }
}
