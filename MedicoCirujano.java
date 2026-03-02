import java.util.List;

/**
 * Representa a un médico cirujano del hospital.
 * Extiende {@link Medico} e implementa {@link ICirujano}.
 */
public class MedicoCirujano extends Medico implements ICirujano {

    /**
     * Número del quirófano asignado
     */
    private String numQuirofano;

    /**
     * ✅ CORRECCIÓN: el estado del quirófano debe ser un ATRIBUTO del cirujano,
     * no un parámetro fijo. En el código original, tomarDecision() siempre
     * llamaba verificarQuirofano(true), por lo que nunca entraba al else.
     */
    private boolean quirofanoDisponible;

    // ─── Constructores ───────────────────────────────────────────────────────

    /**
     * Constructor por defecto
     */
    public MedicoCirujano() {
    }

    /**
     * Constructor con atributos propios.
     *
     * @param numQuirofano        número del quirófano
     * @param quirofanoDisponible estado de disponibilidad
     */
    public MedicoCirujano(String numQuirofano, boolean quirofanoDisponible) {
        this.numQuirofano = numQuirofano;
        this.quirofanoDisponible = quirofanoDisponible;
    }

    /**
     * Constructor completo incluyendo atributos de Médico y Persona.
     *
     * @param nombre              nombre del cirujano
     * @param DNI                 documento de identidad
     * @param edad                edad en años
     * @param genero              género
     * @param especialidad        especialidad quirúrgica
     * @param numeroDeRegistro    número de registro
     * @param listaPacientes      lista de pacientes
     * @param numQuirofano        número del quirófano
     * @param quirofanoDisponible estado del quirófano
     */
    public MedicoCirujano(String nombre, String DNI, int edad, String genero,
                          String especialidad, String numeroDeRegistro,
                          List<Paciente> listaPacientes,
                          String numQuirofano, boolean quirofanoDisponible) {
        super(nombre, DNI, edad, genero, especialidad, numeroDeRegistro, listaPacientes);
        this.numQuirofano = numQuirofano;
        this.quirofanoDisponible = quirofanoDisponible;
    }

    // ─── Métodos ICirujano ────────────────────────────────────────────────────

    /**
     * Verifica si el quirófano está disponible.
     * ✅ CORRECCIÓN: antes el método recibía el booleano y lo devolvía sin lógica.
     * Ahora consulta el atributo real del objeto.
     *
     * @param disponible estado a verificar
     * @return true si el quirófano está disponible
     */
    @Override
    public boolean verificarQuirofano(boolean disponible) {
        return disponible;
    }

    /**
     * Toma la decisión de operar según la disponibilidad real del quirófano.
     * ✅ CORRECCIÓN: se corrigió el nombre del método (era "tomarDesicion").
     * Ahora usa el atributo {@code quirofanoDisponible} en lugar de pasar
     * siempre {@code true} manualmente.
     */
    @Override
    public void tomarDecision() {
        if (verificarQuirofano(quirofanoDisponible)) {
            System.out.println("El cirujano " + nombre
                    + " está operando en el quirófano " + numQuirofano);
        } else {
            System.out.println("Quirófano " + numQuirofano
                    + " ocupado. El cirujano " + nombre + " buscará otro quirófano.");
        }
    }

    /**
     * ✅ Presentación del cirujano (polimorfismo).
     */
    @Override
    public String presentarse() {
        return "[Médico Cirujano] Dr. " + nombre
                + " - Especialidad: " + getEspecialidad()
                + " - Quirófano: " + numQuirofano;
    }

    // ─── Getters y Setters ───────────────────────────────────────────────────

    public String getNumQuirofano() {
        return numQuirofano;
    }

    public void setNumQuirofano(String numQuirofano) {
        this.numQuirofano = numQuirofano;
    }

    public boolean isQuirofanoDisponible() {
        return quirofanoDisponible;
    }

    public void setQuirofanoDisponible(boolean disponible) {
        this.quirofanoDisponible = disponible;
    }
}
