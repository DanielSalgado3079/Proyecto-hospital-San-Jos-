/**
 * Representa a un paciente del hospital.
 */
public class Paciente extends Persona {

    /**
     * Número de historial clínico
     */
    private String numeroHistorial;

    /**
     * EPS a la que está afiliado
     */
    private String EPS;

    /**
     * Saldo disponible del paciente
     */
    private double saldo;

    /**
     * Síntoma del paciente
     */
    private String sintoma;

    //Constructores

    /**
     * Constructor por defecto
     */
    public Paciente() {
    }

    /**
     * Constructor con parámetros básicos.
     *
     * @param numeroHistorial historial del paciente
     * @param DNI             documento de identidad
     * @param saldo           saldo disponible
     */
    public Paciente(String numeroHistorial, String DNI, double saldo) {
        this.numeroHistorial = numeroHistorial;
        this.DNI = DNI;
        this.saldo = saldo;
    }

    /**
     * Constructor completo con todos los atributos.
     *
     * @param nombre          nombre del paciente
     * @param DNI             documento de identidad
     * @param edad            edad en años
     * @param genero          género
     * @param numeroHistorial número de historial clínico
     * @param EPS             entidad prestadora de salud
     * @param saldo           saldo disponible
     * @param sintoma         síntoma principal del paciente
     */
    public Paciente(String nombre, String DNI, int edad, String genero,
                    String numeroHistorial, String EPS, double saldo, String sintoma) {
        super(nombre, DNI, edad, genero);
        this.numeroHistorial = numeroHistorial;
        this.EPS = EPS;
        this.saldo = saldo;
        this.sintoma = sintoma;
    }

    //Métodos

    /**
     * Muestra el síntoma del paciente
     *
     * @return síntoma del paciente
     */
    public String mostrarSintomas() {
        return sintoma;
    }

    /**
     * Verifica si el paciente tiene saldo suficiente para pagar la consulta.
     *
     * @param precioConsulta costo de la consulta a pagar
     * @return mensaje del resultado del pago
     */
    public String verificarPresupuesto(double precioConsulta) {
        String resultado;
        if (this.saldo >= precioConsulta) {
            this.saldo -= precioConsulta;   // descuenta el saldo si paga
            resultado = "Éxito";
        } else {
            resultado = "Rechazado (Fondos insuficientes)";
        }
        return String.format(
                "El paciente %s intenta pagar $%.1f. Saldo actual: $%.1f -> Resultado: %s",
                nombre, precioConsulta, saldo + (resultado.equals("Éxito") ? precioConsulta : 0),
                resultado
        );
    }

    /**
     * Método heredado de la clase Persona
     * El paciente se presenta con sus datos
     */
    @Override
    public String presentarse() {
        return "[Paciente] " + nombre
                + " - EPS: " + EPS
                + " - Síntoma: " + sintoma;
    }

    //Getters y Setters

    public String getNumeroHistorial() {
        return numeroHistorial;
    }

    public void setNumeroHistorial(String numeroHistorial) {
        this.numeroHistorial = numeroHistorial;
    }

    public String getEPS() {
        return EPS;
    }

    public void setEPS(String EPS) {
        this.EPS = EPS;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getSintoma() {
        return sintoma;
    }

    public void setSintoma(String sintoma) {
        this.sintoma = sintoma;
    }
}