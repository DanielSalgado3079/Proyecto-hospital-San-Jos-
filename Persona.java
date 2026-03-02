/**
 * Clase abstracta que representa a cualquier persona dentro del sistema hospitalario.
 * Médico y Paciente heredan de esta clase.
 */
public abstract class Persona {

    /**
     * Nombre completo de la persona
     */
    protected String nombre;

    /**
     * Documento Nacional de Identidad
     */
    protected String DNI;

    /**
     * Edad en años
     */
    protected int edad;

    /**
     * Género de la persona
     */
    protected String genero;

    /**
     * Constructor por defecto.
     */
    public Persona() {
    }

    /**
     * Constructor con parámetros.
     *
     * @param nombre nombre de la persona
     * @param DNI    documento de identidad
     * @param edad   edad en años
     * @param genero género de la persona
     */
    public Persona(String nombre, String DNI, int edad, String genero) {
        this.nombre = nombre;
        this.DNI = DNI;
        this.edad = edad;
        this.genero = genero;
    }

    //Getters y Setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    //Método abstracto

    /**
     * Muestra la información de presentación de la persona.
     */
    public abstract String presentarse();
}